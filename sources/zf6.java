// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zf6 implements gr6, fy4, f27, x37, kv2, v37 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* synthetic */ void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // gr6
    public final int a(Object obj) {
        String str = ((yq6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // kv2
    public final void accept(Object obj) {
        bn8 bn8Var = (bn8) obj;
        switch (this.a) {
            case 19:
                bn8Var.C0();
                break;
            case 20:
                bn8Var.d0();
                break;
            case 21:
            default:
                bn8Var.I();
                break;
            case 22:
                bn8Var.E0();
                break;
            case 23:
                bn8Var.C();
                break;
        }
    }

    @Override // f27
    public final void b(e17 e17Var, int i) {
        switch (this.a) {
            case 14:
                e17Var.getClass();
                break;
            case 15:
                e17Var.b(i);
                break;
            default:
                e17Var.getClass();
                break;
        }
    }

    @Override // v37
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        switch (this.a) {
            case 27:
                bn8Var.w0(list);
                break;
            default:
                bn8Var.w0(list);
                break;
        }
    }

    @Override // x37
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        switch (this.a) {
            case 17:
                g27Var.getClass();
                throw new ClassCastException();
            case 18:
                g27Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                g27Var.getClass();
                throw new ClassCastException();
            case 21:
                return g27Var.m(f17Var);
            case 24:
                g27Var.getClass();
                throw new ClassCastException();
            case 25:
                yrf yrfVar = g27Var.e;
                g27Var.q(f17Var);
                yrfVar.getClass();
                return tve.c(new aha(-6));
        }
    }

    @Override // fy4
    public final Object m(Object obj) {
        switch (this.a) {
            case 8:
                return new TLRPC.TL_messageEntityBold();
            case 9:
                return new TLRPC.TL_messageEntityItalic();
            case 10:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    public /* synthetic */ zf6(byte b) {
        this.a = b;
    }
}
