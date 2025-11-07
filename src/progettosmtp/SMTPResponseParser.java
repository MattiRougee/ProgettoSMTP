package progettosmtp;

public class SMTPResponseParser {

    public static SMTPResponse parse(String rawResponse) {
        try {
            int code = Integer.parseInt(rawResponse.substring(0, 3));
            String message = rawResponse.substring(4);
            return new SMTPResponse(code, message, rawResponse);
        } catch (Exception e) {
            return new SMTPResponse(500, "Errore di parsing", rawResponse);
        }
    }

    public static boolean isSuccessCode(int code) {
        return code >= 200 && code < 300;
    }

    public static boolean isErrorCode(int code) {
        return code >= 400;
    }

    public static String getResponseType(int code) {
        if (code >= 100 && code < 200) {
            return "";
        } else if (code >= 200 && code < 300) {
            return "";
        } else if (code >= 300 && code < 400) {
            return "";
        } else if (code >= 400 && code < 500) {
            return "";
        } else if (code >= 500 && code < 600) {
            return "";
        } else {
            return "Sconosciuto";
        }
    }
}
