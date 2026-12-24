// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xe4 extends Exception {
    public static final yq9 b;
    public final int a;

    static {
        r06 r06Var = new r06(4);
        r06Var.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        r06Var.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        r06Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        r06Var.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        r06Var.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        r06Var.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        r06Var.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        r06Var.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        r06Var.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        r06Var.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        r06Var.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        r06Var.E("ERROR_CODE_DECODING_FAILED", 3002);
        r06Var.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        r06Var.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        r06Var.E("ERROR_CODE_ENCODING_FAILED", 4002);
        r06Var.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        r06Var.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        r06Var.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        r06Var.E("ERROR_CODE_MUXING_FAILED", 7001);
        r06Var.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        r06Var.E("ERROR_CODE_MUXING_APPEND", 7003);
        b = r06Var.D();
    }

    public xe4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static xe4 a(int i, Throwable th) {
        return new xe4("Asset loader error", th, i, 0);
    }

    public static xe4 b(g50 g50Var, String str) {
        StringBuilder p = j19.p("Audio error: ", str, ", audioFormat=");
        p.append(g50Var.a);
        return new xe4(p.toString(), g50Var, 6001, 0);
    }

    public static xe4 c(Exception exc, int i, da4 da4Var) {
        return new xe4("Codec exception: " + da4Var, exc, i, 0);
    }

    public static xe4 d(Exception exc) {
        return exc instanceof RuntimeException ? new xe4("Unexpected runtime error", exc, 1001, 0) : new xe4("Unexpected error", exc, 1000, 0);
    }

    public static xe4 e(v0d v0dVar) {
        return new xe4("Video frame processing error", v0dVar, 5001, 0);
    }
}
