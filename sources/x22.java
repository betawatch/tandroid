// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements zqa, ara, bx4, bw4, ed, phc, l83, uhc, xr2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ x22(byte b) {
        this.a = b;
    }

    public static gl2 a() {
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
                        return new gl2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // bw4
    public final boolean c(rr6 rr6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(rr6Var);
        }
    }

    @Override // l83
    public final n83 createDataSource() {
        return new jx(a.b);
    }

    @Override // ara
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((y22) obj).setLoadProgress(f);
                break;
            case 3:
                ((d32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                rl2 rl2Var = (rl2) obj;
                rl2Var.N1 = f;
                if (rl2Var.getParent() != null) {
                    ((View) rl2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                rl2 rl2Var2 = (rl2) obj;
                rl2Var2.O1 = f;
                if (rl2Var2.getParent() != null) {
                    ((View) rl2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                rl2 rl2Var3 = (rl2) obj;
                rl2Var3.P1 = f;
                if (rl2Var3.getParent() != null) {
                    ((View) rl2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                rl2 rl2Var4 = (rl2) obj;
                rl2Var4.Q1 = f;
                if (rl2Var4.getParent() != null) {
                    ((View) rl2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // xr2
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // phc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? ue6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // zqa
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((y22) obj).c;
            case 2:
                return ((d32) obj).getSwipeOffsetY();
            case 17:
                return ((rl2) obj).N1;
            case 19:
                return ((rl2) obj).O1;
            case 21:
                return ((rl2) obj).P1;
            default:
                return ((rl2) obj).Q1;
        }
    }

    @Override // bx4
    public final Object j(Object obj) {
        switch (this.a) {
            case 4:
                bra braVar = d32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 6:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }
}
