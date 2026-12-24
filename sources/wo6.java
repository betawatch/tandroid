// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wo6 implements w07, l45, hb7, zc7, ny2 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str) {
        throw new IOException(str);
    }

    @Override // w07
    public final int a(Object obj) {
        String str = ((o07) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ny2
    public final void accept(Object obj) {
        px8 px8Var = (px8) obj;
        switch (this.a) {
            case 24:
                px8Var.C0();
                break;
            case 25:
                px8Var.d0();
                break;
            case 26:
            default:
                px8Var.C();
                break;
            case 27:
                px8Var.E0();
                break;
        }
    }

    @Override // hb7
    public final void f(ga7 ga7Var, int i) {
        switch (this.a) {
            case 19:
                ga7Var.getClass();
                break;
            case 20:
                ga7Var.b(i);
                break;
            default:
                ga7Var.getClass();
                break;
        }
    }

    @Override // l45
    public final Object l(Object obj) {
        switch (this.a) {
            case 13:
                return new TLRPC.TL_messageEntityBold();
            case 14:
                return new TLRPC.TL_messageEntityItalic();
            case 15:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        switch (this.a) {
            case 22:
                ib7Var.getClass();
                throw new ClassCastException();
            case 23:
                ib7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ib7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ib7Var.m(ha7Var);
        }
    }

    public /* synthetic */ wo6(byte b) {
        this.a = b;
    }
}
