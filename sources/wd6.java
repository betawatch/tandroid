// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd6 implements cp6, fw4, c07, u17, xt2, s17 {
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

    @Override // cp6
    public final int a(Object obj) {
        String str = ((uo6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // xt2
    public final void accept(Object obj) {
        yj8 yj8Var = (yj8) obj;
        switch (this.a) {
            case 19:
                yj8Var.C0();
                break;
            case 20:
                yj8Var.d0();
                break;
            case 21:
            default:
                yj8Var.I();
                break;
            case 22:
                yj8Var.E0();
                break;
            case 23:
                yj8Var.C();
                break;
        }
    }

    @Override // c07
    public final void b(bz6 bz6Var, int i) {
        switch (this.a) {
            case 14:
                bz6Var.getClass();
                break;
            case 15:
                bz6Var.b(i);
                break;
            default:
                bz6Var.getClass();
                break;
        }
    }

    @Override // s17
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        switch (this.a) {
            case 27:
                yj8Var.w0(list);
                break;
            default:
                yj8Var.w0(list);
                break;
        }
    }

    @Override // fw4
    public final Object k(Object obj) {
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

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        switch (this.a) {
            case 17:
                d07Var.getClass();
                throw new ClassCastException();
            case 18:
                d07Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                d07Var.getClass();
                throw new ClassCastException();
            case 21:
                return d07Var.m(cz6Var);
            case 24:
                d07Var.getClass();
                throw new ClassCastException();
            case 25:
                hof hofVar = d07Var.e;
                d07Var.q(cz6Var);
                hofVar.getClass();
                return zre.c(new zda(-6));
        }
    }

    public /* synthetic */ wd6(byte b) {
        this.a = b;
    }
}
