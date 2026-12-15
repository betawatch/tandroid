// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc3 implements pe6, et2, vd, uyb, vyb, lu3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        Set H = mo2Var.H(jb0.class);
        p55 p55Var = p55.b;
        if (p55Var == null) {
            synchronized (p55.class) {
                p55Var = p55.b;
                if (p55Var == null) {
                    p55Var = new p55((byte) 0);
                    p55.b = p55Var;
                }
            }
        }
        return new ig3(H, p55Var);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(za4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(za4.class).getConstructor(null);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        switch (this.a) {
            case 27:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 28:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            default:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
        }
    }

    @Override // vyb
    public final void e(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof lp2) {
            Drawable drawable = ((lp2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // uyb
    public final int g(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof lp2)) {
            return 0;
        }
        Drawable drawable = ((lp2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // pe6
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 0:
                pkVar.getClass();
                break;
            case 1:
                pkVar.getClass();
                break;
            case 2:
                pkVar.getClass();
                break;
            case 3:
                pkVar.getClass();
                break;
            case 4:
                pkVar.getClass();
                break;
            case 5:
                pkVar.getClass();
                break;
            case 6:
                pkVar.getClass();
                break;
            case 7:
                pkVar.getClass();
                break;
            case 8:
                pkVar.getClass();
                break;
            case 9:
                pkVar.getClass();
                break;
            case 10:
                pkVar.getClass();
                break;
            default:
                pkVar.getClass();
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 17:
                ij7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                ij7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ yc3(byte b) {
        this.a = b;
    }

    @Override // lu3
    public final void release() {
    }
}
