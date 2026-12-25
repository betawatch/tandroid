// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz1 implements cl, lo0, xz5, l4b, m4b, j45, j35, we, wwc, ic3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zz1(byte b) {
        this.a = b;
    }

    public static ro2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = open.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        open.close();
                        return new ro2(new PrismaHighlighter(byteArray));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // m4b
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((m52) obj).setLoadProgress(f);
                break;
            case 6:
                ((r52) obj).setSwipeOffsetY(f);
                break;
            case 21:
                cp2 cp2Var = (cp2) obj;
                cp2Var.Q1 = f;
                if (cp2Var.getParent() != null) {
                    ((View) cp2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                cp2 cp2Var2 = (cp2) obj;
                cp2Var2.R1 = f;
                if (cp2Var2.getParent() != null) {
                    ((View) cp2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                cp2 cp2Var3 = (cp2) obj;
                cp2Var3.S1 = f;
                if (cp2Var3.getParent() != null) {
                    ((View) cp2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                cp2 cp2Var4 = (cp2) obj;
                cp2Var4.T1 = f;
                if (cp2Var4.getParent() != null) {
                    ((View) cp2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // j35
    public final boolean c(l17 l17Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(l17Var);
        }
    }

    @Override // ic3
    public final kc3 createDataSource() {
        return new kz(a.b);
    }

    @Override // l4b
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((m52) obj).c;
            case 5:
                return ((r52) obj).getSwipeOffsetY();
            case 20:
                return ((cp2) obj).Q1;
            case 22:
                return ((cp2) obj).R1;
            case 24:
                return ((cp2) obj).S1;
            default:
                return ((cp2) obj).T1;
        }
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? uo6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // j45
    public final Object l(Object obj) {
        switch (this.a) {
            case 7:
                n4b n4bVar = r52.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        return d7c.q1(0.94f, d7c.u0(d7c.A8, z6cVar));
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof vi9) {
            vi9 vi9Var = (vi9) s;
            vi9Var.L(0);
            vi9Var.stop();
            vi9Var.P(false, 0.0f);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 9:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
