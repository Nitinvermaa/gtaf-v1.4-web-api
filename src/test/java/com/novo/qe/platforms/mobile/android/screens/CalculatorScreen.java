//package com.novo.qe.platforms.mobile.android.screens;
//
//import com.gl.testngfw.api.MobileUiControl;
//import com.gl.testngfw.api.ScreenPattern;
//import com.gl.testngfw.enums.MobileElementType;
//import com.gl.testngfw.logging.VerificationFailException;
//import com.gl.testngfw.logging.Verify;
//
//public class CalculatorScreen extends ScreenPattern {
//    String Expected_Total_Add = "40";
//    String Actual_Total_Add;
//    private static final String Numbers_Btw = "com.sec.android.app.popupcalculator:id/calc_keypad_btn_0";
//    private static final String Result_TxtBox = "com.sec.android.app.popupcalculator:id/calc_edt_formula";
//    private static final String Plus_Btw = "com.sec.android.app.popupcalculator:id/calc_keypad_btn_add";
//    private static final String Equal_Btw = "com.sec.android.app.popupcalculator:id/calc_keypad_btn_equal";
//
//    public MobileUiControl getNumber_Btw(String number) {
//        return getUIControl(Numbers_Btw + number, "Mobile: Pressing" + number + "button on calculator keyboard", MobileElementType.BY_ID);
//    }
//
//    public MobileUiControl getResult_TxtBox() {
//        return getUIControl(Result_TxtBox, "Mobile:Result text box for displaying numbers", MobileElementType.BY_ID);
//    }
//
//    public MobileUiControl getAdd_Btw() {
//        return getUIControl(Plus_Btw, "Mobile: Pressing + button on calculator keyboard", MobileElementType.BY_ID);
//    }
//
//    public MobileUiControl getEqual_Btw() {
//        return getUIControl(Equal_Btw, "Mobile: Pressing = button on calculator keyboard", MobileElementType.BY_ID);
//    }
//
//    //Enter two numbers from calculator keyboard
//    public void EnterNumbers(String number) {
//        for (char ch : number.toCharArray()) {
//            if (Character.isDigit(ch))
//                getNumber_Btw(String.valueOf(ch)).click();
//        }
//    }
//
//    //Verify the addition of two numbers results
//    public void VerifyAdditionResults() throws VerificationFailException {
//        Actual_Total_Add = getResult_TxtBox().getText();
//        String myresult = Actual_Total_Add;
//        String arr[] = myresult.split(" ", 2);
//        Actual_Total_Add = arr[0];
//        Verify.verifyEquals(Actual_Total_Add, Expected_Total_Add, "The Results are correct");
//    }
//}
