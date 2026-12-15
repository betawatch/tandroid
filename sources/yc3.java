// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc3 implements re6, et2, vd, bzb, czb, nu3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        Set H = mo2Var.H(jb0.class);
        r55 r55Var = r55.b;
        if (r55Var == null) {
            synchronized (r55.class) {
                r55Var = r55.b;
                if (r55Var == null) {
                    r55Var = new r55((byte) 0);
                    r55.b = r55Var;
                }
            }
        }
        return new ig3(H, r55Var);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(bb4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(bb4.class).getConstructor(null);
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

    @Override // czb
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

    @Override // bzb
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

    @Override // re6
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
                lj7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                lj7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ yc3(byte b) {
        this.a = b;
    }

    @Override // nu3
    public final void release() {
    }
}
