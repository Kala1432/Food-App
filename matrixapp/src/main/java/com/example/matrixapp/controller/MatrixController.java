package com.example.matrixapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class MatrixController {
	@PostMapping("/calculate")
	public String calculateMatrix(
	        @RequestParam("size") int size,
	        @RequestParam("matrix") List<Double> matrix,
	        Model model) {

	    double[][] mat = new double[size][size];
	    for (int i = 0, idx = 0; i < size; i++) {
	        for (int j = 0; j < size; j++, idx++) {
	            mat[i][j] = matrix.get(idx);
	        }
	    }

	    double[][] inverse = invertMatrix(mat);
	    List<Double> eigenvalues = findEigenvalues(mat);

	    model.addAttribute("original", mat);
	    model.addAttribute("inverse", inverse);
	    model.addAttribute("eigenvalues", eigenvalues);
	    return "matrix-result";
	}



   
    private double[][] invertMatrix(double[][] a) {
        int n = a.length;
        double[][] aug = new double[n][2 * n];

      
        for (int i = 0; i < n; i++) {
            System.arraycopy(a[i], 0, aug[i], 0, n);
            aug[i][n + i] = 1;
        }

       
        for (int i = 0; i < n; i++) {
            double pivot = aug[i][i];
            if (pivot == 0) continue;
            for (int j = 0; j < 2 * n; j++) aug[i][j] /= pivot;

            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = aug[k][i];
                    for (int j = 0; j < 2 * n; j++) {
                        aug[k][j] -= factor * aug[i][j];
                    }
                }
            }
        }

        
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++)
            System.arraycopy(aug[i], n, inv[i], 0, n);
        return inv;
    }


    private List<Double> findEigenvalues(double[][] m) {
        int n = m.length;
        List<Double> roots = new ArrayList<>();
        if (n == 2) {
            double a = 1;
            double b = -1 * (m[0][0] + m[1][1]);
            double c = m[0][0]*m[1][1] - m[0][1]*m[1][0];
            double disc = b*b - 4*a*c;

            if (disc >= 0) {
                roots.add((-b + Math.sqrt(disc)) / (2 * a));
                roots.add((-b - Math.sqrt(disc)) / (2 * a));
            }
        } else {
            roots.add(Double.NaN); 
        }
        return roots;
    }

    @GetMapping("/")
    public String home() {
        return "matrix-input";
    }
    
    
}
