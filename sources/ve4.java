// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ve4 extends Exception {
    public static final yp9 b;
    public final int a;

    static {
        n06 n06Var = new n06(4);
        n06Var.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        n06Var.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        n06Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        n06Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        n06Var.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        n06Var.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        n06Var.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        n06Var.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        n06Var.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        n06Var.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        n06Var.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        n06Var.E("ERROR_CODE_DECODING_FAILED", 3002);
        n06Var.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        n06Var.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        n06Var.E("ERROR_CODE_ENCODING_FAILED", 4002);
        n06Var.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        n06Var.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        n06Var.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        n06Var.E("ERROR_CODE_MUXING_FAILED", 7001);
        n06Var.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        n06Var.E("ERROR_CODE_MUXING_APPEND", 7003);
        b = n06Var.D();
    }

    public ve4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static ve4 a(int i, Throwable th) {
        return new ve4("Asset loader error", th, i, 0);
    }

    public static ve4 b(g50 g50Var, String str) {
        StringBuilder p = k09.p("Audio error: ", str, ", audioFormat=");
        p.append(g50Var.a);
        return new ve4(p.toString(), g50Var, 6001, 0);
    }

    public static ve4 c(Exception exc, int i, ba4 ba4Var) {
        return new ve4("Codec exception: " + ba4Var, exc, i, 0);
    }

    public static ve4 d(Exception exc) {
        return exc instanceof RuntimeException ? new ve4("Unexpected runtime error", exc, 1001, 0) : new ve4("Unexpected error", exc, 1000, 0);
    }

    public static ve4 e(jzc jzcVar) {
        return new ve4("Video frame processing error", jzcVar, 5001, 0);
    }
}
