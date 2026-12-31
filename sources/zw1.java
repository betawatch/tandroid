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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements qk, gn0, xq5, fpa, gpa, qx4, qw4, te, sjf, r73 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zw1(byte b) {
        this.a = b;
    }

    public static kk2 a() {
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
                        return new kk2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof a79) {
            a79 a79Var = (a79) s;
            a79Var.L(0);
            a79Var.stop();
            a79Var.P(false, 0.0f);
        }
    }

    @Override // gpa
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((g22) obj).setLoadProgress(f);
                break;
            case 6:
                ((l22) obj).setSwipeOffsetY(f);
                break;
            case 21:
                vk2 vk2Var = (vk2) obj;
                vk2Var.Q1 = f;
                if (vk2Var.getParent() != null) {
                    ((View) vk2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                vk2 vk2Var2 = (vk2) obj;
                vk2Var2.R1 = f;
                if (vk2Var2.getParent() != null) {
                    ((View) vk2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                vk2 vk2Var3 = (vk2) obj;
                vk2Var3.S1 = f;
                if (vk2Var3.getParent() != null) {
                    ((View) vk2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                vk2 vk2Var4 = (vk2) obj;
                vk2Var4.T1 = f;
                if (vk2Var4.getParent() != null) {
                    ((View) vk2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // r73
    public final t73 createDataSource() {
        return new py(a.b);
    }

    @Override // qw4
    public final boolean d(ds6 ds6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(ds6Var);
        }
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        return ave.q1(0.94f, ave.u0(ave.A8, wueVar));
    }

    @Override // fpa
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((g22) obj).c;
            case 5:
                return ((l22) obj).getSwipeOffsetY();
            case 20:
                return ((vk2) obj).Q1;
            case 22:
                return ((vk2) obj).R1;
            case 24:
                return ((vk2) obj).S1;
            default:
                return ((vk2) obj).T1;
        }
    }

    @Override // sjf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? rf6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // qx4
    public final Object k(Object obj) {
        switch (this.a) {
            case 7:
                hpa hpaVar = l22.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 9:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
