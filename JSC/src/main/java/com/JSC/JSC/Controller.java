package com.JSC.JSC;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@org.springframework.stereotype.Controller
public class Controller {
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/calculate")
    public ModelAndView calculate(
            @RequestParam double num1,
            @RequestParam(required = false, defaultValue = "0") double num2,
            @RequestParam String operation) {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("result");

        double result = 0;

        switch (operation) {

            case "add": result = num1 + num2; break;
            case "sub": result = num1 - num2; break;
            case "mul": result = num1 * num2; break;

            case "div":
                if (num2 == 0) {
                    mv.addObject("result", "Cannot divide by zero");
                    return mv;
                }
                result = num1 / num2;
                break;

            case "mod":
                result = num1 % num2;
                break;

            case "pow":
                result = Math.pow(num1, num2);
                break;

            case "square":
                result = num1 * num1;
                break;

            case "cube":
                result = num1 * num1 * num1;
                break;

            case "sqrt":
                result = Math.sqrt(num1);
                break;

            case "cbrt":
                result = Math.cbrt(num1);
                break;

            case "sin":
                result = Math.sin(Math.toRadians(num1));
                break;

            case "cos":
                result = Math.cos(Math.toRadians(num1));
                break;

            case "tan":
                result = Math.tan(Math.toRadians(num1));
                break;

            case "log":
                result = Math.log10(num1);
                break;

            case "ln":
                result = Math.log(num1);
                break;

            case "exp":
                result = Math.exp(num1);
                break;

            case "abs":
                result = Math.abs(num1);
                break;

            case "ceil":
                result = Math.ceil(num1);
                break;

            case "floor":
                result = Math.floor(num1);
                break;

            case "round":
                result = Math.round(num1);
                break;

            case "max":
                result = Math.max(num1, num2);
                break;

            case "min":
                result = Math.min(num1, num2);
                break;

            case "inverse":
                result = 1 / num1;
                break;

            case "pi":
                result = Math.PI;
                break;

            case "e":
                result = Math.E;
                break;

            case "random":
                result = Math.random();
                break;

            case "factorial":
                long fact = 1;
                int n = (int) num1;
                for (int i = 1; i <= n; i++) {
                    fact *= i;
                }
                mv.addObject("result", fact);
                return mv;

            default:
                mv.addObject("result", "Invalid Operation");
                return mv;
        }

        mv.addObject("result", result);
        return mv;
    }
}
