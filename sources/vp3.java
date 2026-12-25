// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vp3 implements uo4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ eq3 b;

    public vp3(eq3 eq3Var, Context context) {
        this.b = eq3Var;
        this.a = context;
    }

    @Override // uo4
    public final void a(float f) {
        eq3 eq3Var = this.b;
        if (f != 1.0f || eq3Var.i0[1].getVisibility() == 0 || eq3Var.o2) {
            boolean z = eq3Var.n3;
            dq3[] dq3VarArr = eq3Var.i0;
            if (z) {
                dq3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                eq3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * eq3Var.i0[0].getMeasuredWidth()));
            } else {
                dq3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                eq3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - eq3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                dq3[] dq3VarArr2 = eq3Var.i0;
                dq3 dq3Var = dq3VarArr2[0];
                dq3VarArr2[0] = dq3VarArr2[1];
                dq3VarArr2[1] = dq3Var;
                dq3Var.setVisibility(8);
                eq3Var.r5(true);
                eq3Var.x5(false);
                eq3Var.N5(-1, true);
                eq3Var.D0.T = false;
                eq3Var.T2(eq3Var.i0[0]);
                eq3Var.i0[0].d.getClass();
                eq3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // uo4
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(ip7 ip7Var) {
        boolean c = ip7Var.c();
        eq3 eq3Var = this.b;
        if (c) {
            lw4.X0(eq3Var, ip7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq3Var.getParentActivity());
        String M0 = uo6.M0(2131750713, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131750712, null);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new jb2(this, ip7Var, (byte) 28));
        eq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, eq3Var.getResourceProvider());
        }
    }

    @Override // uo4
    public final void e() {
        this.b.Z4(true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if ((r10 & (-1537)) != 0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0180  */
    @Override // uo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(xo4 xo4Var) {
        a aVar;
        ip7 ip7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ip7 ip7Var2;
        ip7 ip7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat O0;
        eq3 eq3Var = this.b;
        if (eq3Var.W0 == 0) {
            aVar = ((e) eq3Var).actionBar;
            if (!aVar.E() && eq3Var.X == 0.0f) {
                d76 d76Var = eq3Var.P0;
                if (d76Var != null && d76Var.G()) {
                    eq3Var.P0.v();
                    eq3Var.P0 = null;
                    return false;
                }
                if (xo4Var.getId() != eq3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = eq3Var.getMessagesController().V0();
                    int id = xo4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        ip7Var = (ip7) V0.get(xo4Var.getId());
                        z = ip7Var != null;
                        boolean[] zArr = {true};
                        cq7 messagesController = eq3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(eq3Var.b3) : messagesController.y);
                        if (ip7Var == null) {
                            ip7Var2 = (ip7) eq3Var.getMessagesController().V0().get(xo4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ip7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ip7Var2.a(eq3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ip7Var2.c()) {
                                    if (ip7Var2.i.isEmpty()) {
                                        int i8 = ip7Var2.g;
                                        int i9 = cq7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ip7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ip7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = eq3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && eo4.q0(O0)) {
                                                zArr[0] = false;
                                                break;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                i6 = 1;
                                if (i6 != 0) {
                                }
                            }
                            if (arrayList.isEmpty()) {
                                z3 = false;
                                z2 = i6;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        z5 = true;
                                        break;
                                    }
                                    if (!eq3Var.getMessagesController().t2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
                                        z5 = false;
                                        break;
                                    }
                                    i11++;
                                }
                                z3 = !z5;
                                z2 = i6;
                            }
                        } else {
                            z2 = 0;
                            z3 = false;
                            ip7Var2 = null;
                        }
                        if (z) {
                            eq3Var.getMessagesController().getClass();
                            if (ip7Var2 != null && (ip7Var2.g & 64) == 0) {
                                ip7Var3 = ip7Var2;
                            }
                            ip7Var3 = null;
                        } else {
                            ArrayList V02 = eq3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((ip7) V02.get(i12)).d()) {
                                    ip7Var3 = (ip7) V02.get(i12);
                                    break;
                                }
                            }
                            ip7Var3 = null;
                        }
                        z4 = ip7Var3 == null && eq3Var.getMessagesController().w0(ip7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        d76 K = d76.K(eq3Var, xo4Var);
                        up3 up3Var = new up3((byte) 0);
                        Paint paint = new Paint(1);
                        up3Var.b = paint;
                        up3Var.c = new RectF();
                        paint.setColor(eq3Var.getThemedColor(d7c.A8));
                        K.Z(up3Var);
                        K.l(R.drawable.tabs_reorder, uo6.M0(2131750628, null), new hg3(this, (byte) 14), eq3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, uo6.M0(i2, str), new tp3(this, z, ip7Var), false);
                        boolean z7 = ip7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = uo6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = uo6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new jn7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, uo6.M0(2131748321, null), new bk3(this, arrayList, (byte) 7), z6);
                        boolean z9 = ip7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, uo6.M0(i5, null), new tp3(this, ip7Var3, z4), z9);
                        K.l(R.drawable.msg_share, eo4.M0((ip7Var2 == null && ip7Var2.e()) ? -1 : 0, uo6.M0(2131748564, null), true), new v33(this, zArr, ip7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new bk3(this, ip7Var, (byte) 8), uo6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(cn.M(-12.0f), cn.M(-4.0f));
                        K.c0();
                        eq3Var.P0 = K;
                        return true;
                    }
                }
                ip7Var = null;
                if (ip7Var != null) {
                }
                boolean[] zArr2 = {true};
                cq7 messagesController2 = eq3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(eq3Var.b3) : messagesController2.y);
                if (ip7Var == null) {
                }
                if (z) {
                }
                if (ip7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                d76 K2 = d76.K(eq3Var, xo4Var);
                up3 up3Var2 = new up3((byte) 0);
                Paint paint2 = new Paint(1);
                up3Var2.b = paint2;
                up3Var2.c = new RectF();
                paint2.setColor(eq3Var.getThemedColor(d7c.A8));
                K2.Z(up3Var2);
                K2.l(R.drawable.tabs_reorder, uo6.M0(2131750628, null), new hg3(this, (byte) 14), eq3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, uo6.M0(i2, str), new tp3(this, z, ip7Var), false);
                if (ip7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new jn7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, uo6.M0(2131748321, null), new bk3(this, arrayList, (byte) 7), z62);
                if (ip7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, uo6.M0(i5, null), new tp3(this, ip7Var3, z4), z9);
                K2.l(R.drawable.msg_share, eo4.M0((ip7Var2 == null && ip7Var2.e()) ? -1 : 0, uo6.M0(2131748564, null), true), new v33(this, zArr2, ip7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new bk3(this, ip7Var, (byte) 8), uo6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(cn.M(-12.0f), cn.M(-4.0f));
                K2.c0();
                eq3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // uo4
    public final boolean h() {
        d76 d76Var = this.b.P0;
        return d76Var != null && d76Var.G();
    }

    @Override // uo4
    public final void i(int i) {
        c((ip7) this.b.getMessagesController().V0().get(i));
    }

    @Override // uo4
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            dq3[] dq3VarArr = this.b.i0;
            if (i3 >= dq3VarArr.length) {
                return;
            }
            dq3 dq3Var = dq3VarArr[i3];
            int i4 = dq3Var.h;
            if (i4 == i) {
                dq3Var.h = i2;
            } else if (i4 == i2) {
                dq3Var.h = i;
            }
            i3++;
        }
    }

    @Override // uo4
    public final int o(int i) {
        eq3 eq3Var = this.b;
        if (eq3Var.W0 == 3) {
            return 0;
        }
        if (i == eq3Var.D0.getDefaultTabId()) {
            return eq3Var.getMessagesStorage().O;
        }
        ArrayList V0 = eq3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((ip7) eq3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // uo4
    public final void r(vo4 vo4Var, boolean z) {
        int i;
        int i2;
        eq3 eq3Var = this.b;
        int i3 = eq3Var.i0[0].h;
        int i4 = vo4Var.a;
        if (i3 != i4) {
            if (vo4Var.f) {
                eq3Var.D0.n(i4);
                i2 = ((e) eq3Var).currentAccount;
                eq3Var.showDialog(new ph6(3, i2, null, this.a, eq3Var));
                return;
            }
            ArrayList V0 = eq3Var.getMessagesController().V0();
            if (vo4Var.e || ((i = vo4Var.a) >= 0 && i < V0.size())) {
                dq3 dq3Var = eq3Var.i0[1];
                dq3Var.h = vo4Var.a;
                dq3Var.setVisibility(0);
                eq3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                eq3Var.r5(false);
                eq3Var.v5(true);
                eq3Var.N5(vo4Var.a, true);
                eq3Var.n3 = z;
            }
        }
    }
}
