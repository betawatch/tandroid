// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb2 b;

    public /* synthetic */ va2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                nb2Var.B2();
                break;
            case 1:
                if (nb2Var.A4.a <= 0) {
                    boolean z = nb2Var.R.p;
                    break;
                }
                break;
            case 2:
                nb2Var.z3();
                break;
            case 3:
                sa9 sa9Var = nb2Var.w;
                sa9Var.a(nb2Var.Kc);
                sa9Var.a(nb2Var.Lc);
                nb2Var.z3();
                n57 n57Var = nb2Var.W5;
                if (n57Var != null) {
                    n57Var.o0(null);
                    n57 n57Var2 = nb2Var.W5;
                    if (n57Var2.z != null) {
                        n57Var2.z = null;
                        n57Var2.l0();
                    }
                    gb2 gb2Var = nb2Var.Eb;
                    if (gb2Var != null) {
                        gb2Var.h1(nb2Var, true);
                        break;
                    }
                }
                break;
            case 4:
                if (nb2Var.m8 && !nb2Var.n8 && nb2Var.o8) {
                    nb2Var.n8 = true;
                    nb2Var.wb.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 5:
                nb2Var.wb.setState(new int[0]);
                nb2Var.invalidate();
                break;
            case 6:
                nb2Var.invalidate();
                break;
            case 7:
                nb2Var.V5 = false;
                nb2Var.getMessageObject().N0 = true;
                l57 l57Var = nb2Var.w3;
                if (l57Var != null) {
                    ArrayList arrayList = l57Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((k57) obj).y.clear();
                    }
                }
                l57 l57Var2 = nb2Var.s3;
                if (l57Var2 != null) {
                    ArrayList arrayList2 = l57Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((k57) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = nb2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((k57) obj3).y.clear();
                        }
                    }
                }
                nb2Var.invalidate();
                break;
            case 8:
                nb2Var.getMessageObject().C.N0 = true;
                nb2Var.Gc.clear();
                nb2Var.invalidate();
                break;
            case 9:
                gb2 gb2Var2 = nb2Var.Eb;
                if (gb2Var2 != null) {
                    gb2Var2.h1(nb2Var, false);
                    break;
                }
                break;
            case 10:
                nb2Var.wb.setState(new int[0]);
                nb2Var.invalidate();
                break;
            case 11:
                nb2Var.post(new va2(nb2Var, (byte) 7));
                break;
            case 12:
                gb2 gb2Var3 = nb2Var.Eb;
                if (gb2Var3 != null) {
                    gb2Var3.C1(nb2Var);
                    break;
                }
                break;
            case 13:
                int i3 = y29.v;
                if (nb2Var != null) {
                    nb2Var.invalidate();
                }
                if (nb2Var.getParent() instanceof View) {
                    ((View) nb2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = y29.v;
                if (nb2Var != null) {
                    nb2Var.invalidate();
                }
                if (nb2Var.getParent() instanceof View) {
                    ((View) nb2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
