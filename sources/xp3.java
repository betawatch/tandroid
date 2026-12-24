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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xp3 implements wo4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ gq3 b;

    public xp3(gq3 gq3Var, Context context) {
        this.b = gq3Var;
        this.a = context;
    }

    @Override // wo4
    public final void a(float f) {
        gq3 gq3Var = this.b;
        if (f != 1.0f || gq3Var.i0[1].getVisibility() == 0 || gq3Var.o2) {
            boolean z = gq3Var.n3;
            fq3[] fq3VarArr = gq3Var.i0;
            if (z) {
                fq3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                gq3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * gq3Var.i0[0].getMeasuredWidth()));
            } else {
                fq3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                gq3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - gq3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                fq3[] fq3VarArr2 = gq3Var.i0;
                fq3 fq3Var = fq3VarArr2[0];
                fq3VarArr2[0] = fq3VarArr2[1];
                fq3VarArr2[1] = fq3Var;
                fq3Var.setVisibility(8);
                gq3Var.r5(true);
                gq3Var.x5(false);
                gq3Var.N5(-1, true);
                gq3Var.D0.T = false;
                gq3Var.T2(gq3Var.i0[0]);
                gq3Var.i0[0].d.getClass();
                gq3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // wo4
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(vp7 vp7Var) {
        boolean c = vp7Var.c();
        gq3 gq3Var = this.b;
        if (c) {
            nw4.X0(gq3Var, vp7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
        String M0 = xo6.M0(2131750713, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131750712, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new lb2(this, vp7Var, (byte) 28));
        gq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, gq3Var.getResourceProvider());
        }
    }

    @Override // wo4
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
    @Override // wo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(zo4 zo4Var) {
        a aVar;
        vp7 vp7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        vp7 vp7Var2;
        vp7 vp7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat N0;
        gq3 gq3Var = this.b;
        if (gq3Var.W0 == 0) {
            aVar = ((e) gq3Var).actionBar;
            if (!aVar.D() && gq3Var.X == 0.0f) {
                g76 g76Var = gq3Var.P0;
                if (g76Var != null && g76Var.G()) {
                    gq3Var.P0.v();
                    gq3Var.P0 = null;
                    return false;
                }
                if (zo4Var.getId() != gq3Var.D0.getDefaultTabId()) {
                    ArrayList U0 = gq3Var.getMessagesController().U0();
                    int id = zo4Var.getId();
                    if (U0 != null && id >= 0 && id < U0.size()) {
                        vp7Var = (vp7) U0.get(zo4Var.getId());
                        z = vp7Var != null;
                        boolean[] zArr = {true};
                        pq7 messagesController = gq3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.X0(gq3Var.b3) : messagesController.y);
                        if (vp7Var == null) {
                            vp7Var2 = (vp7) gq3Var.getMessagesController().U0().get(zo4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (vp7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!vp7Var2.a(gq3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!vp7Var2.c()) {
                                    if (vp7Var2.i.isEmpty()) {
                                        int i8 = vp7Var2.g;
                                        int i9 = pq7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= vp7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) vp7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (N0 = gq3Var.getMessagesController().N0(Long.valueOf(-longValue))) != null && go4.q0(N0)) {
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
                                    if (!gq3Var.getMessagesController().s2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            vp7Var2 = null;
                        }
                        if (z) {
                            gq3Var.getMessagesController().getClass();
                            if (vp7Var2 != null && (vp7Var2.g & 64) == 0) {
                                vp7Var3 = vp7Var2;
                            }
                            vp7Var3 = null;
                        } else {
                            ArrayList U02 = gq3Var.getMessagesController().U0();
                            for (int i12 = 0; i12 < U02.size(); i12++) {
                                if (((vp7) U02.get(i12)).d()) {
                                    vp7Var3 = (vp7) U02.get(i12);
                                    break;
                                }
                            }
                            vp7Var3 = null;
                        }
                        z4 = vp7Var3 == null && gq3Var.getMessagesController().v0(vp7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        g76 K = g76.K(gq3Var, zo4Var);
                        wp3 wp3Var = new wp3((byte) 0);
                        Paint paint = new Paint(1);
                        wp3Var.b = paint;
                        wp3Var.c = new RectF();
                        paint.setColor(gq3Var.getThemedColor(l8c.A8));
                        K.Z(wp3Var);
                        K.l(R.drawable.tabs_reorder, xo6.M0(2131750628, null), new kg3(this, (byte) 13), gq3Var.getMessagesController().U0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, xo6.M0(i2, str), new vp3(this, z, vp7Var), false);
                        boolean z7 = vp7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = xo6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = xo6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new xn7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, xo6.M0(2131748318, null), new dk3(this, arrayList, (byte) 7), z6);
                        boolean z9 = vp7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, xo6.M0(i5, null), new vp3(this, vp7Var3, z4), z9);
                        K.l(R.drawable.msg_share, go4.M0((vp7Var2 == null && vp7Var2.e()) ? -1 : 0, xo6.M0(2131748561, null), true), new x33(this, zArr, vp7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new dk3(this, vp7Var, (byte) 8), xo6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(cn.M(-12.0f), cn.M(-4.0f));
                        K.c0();
                        gq3Var.P0 = K;
                        return true;
                    }
                }
                vp7Var = null;
                if (vp7Var != null) {
                }
                boolean[] zArr2 = {true};
                pq7 messagesController2 = gq3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.X0(gq3Var.b3) : messagesController2.y);
                if (vp7Var == null) {
                }
                if (z) {
                }
                if (vp7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                g76 K2 = g76.K(gq3Var, zo4Var);
                wp3 wp3Var2 = new wp3((byte) 0);
                Paint paint2 = new Paint(1);
                wp3Var2.b = paint2;
                wp3Var2.c = new RectF();
                paint2.setColor(gq3Var.getThemedColor(l8c.A8));
                K2.Z(wp3Var2);
                K2.l(R.drawable.tabs_reorder, xo6.M0(2131750628, null), new kg3(this, (byte) 13), gq3Var.getMessagesController().U0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, xo6.M0(i2, str), new vp3(this, z, vp7Var), false);
                if (vp7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new xn7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, xo6.M0(2131748318, null), new dk3(this, arrayList, (byte) 7), z62);
                if (vp7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, xo6.M0(i5, null), new vp3(this, vp7Var3, z4), z9);
                K2.l(R.drawable.msg_share, go4.M0((vp7Var2 == null && vp7Var2.e()) ? -1 : 0, xo6.M0(2131748561, null), true), new x33(this, zArr2, vp7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new dk3(this, vp7Var, (byte) 8), xo6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(cn.M(-12.0f), cn.M(-4.0f));
                K2.c0();
                gq3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // wo4
    public final boolean h() {
        g76 g76Var = this.b.P0;
        return g76Var != null && g76Var.G();
    }

    @Override // wo4
    public final void i(int i) {
        c((vp7) this.b.getMessagesController().U0().get(i));
    }

    @Override // wo4
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            fq3[] fq3VarArr = this.b.i0;
            if (i3 >= fq3VarArr.length) {
                return;
            }
            fq3 fq3Var = fq3VarArr[i3];
            int i4 = fq3Var.h;
            if (i4 == i) {
                fq3Var.h = i2;
            } else if (i4 == i2) {
                fq3Var.h = i;
            }
            i3++;
        }
    }

    @Override // wo4
    public final int o(int i) {
        gq3 gq3Var = this.b;
        if (gq3Var.W0 == 3) {
            return 0;
        }
        if (i == gq3Var.D0.getDefaultTabId()) {
            return gq3Var.getMessagesStorage().O;
        }
        ArrayList U0 = gq3Var.getMessagesController().U0();
        if (i < 0 || i >= U0.size()) {
            return 0;
        }
        return ((vp7) gq3Var.getMessagesController().U0().get(i)).d;
    }

    @Override // wo4
    public final void r(xo4 xo4Var, boolean z) {
        int i;
        int i2;
        gq3 gq3Var = this.b;
        int i3 = gq3Var.i0[0].h;
        int i4 = xo4Var.a;
        if (i3 != i4) {
            if (xo4Var.f) {
                gq3Var.D0.n(i4);
                i2 = ((e) gq3Var).currentAccount;
                gq3Var.showDialog(new rh6(3, i2, null, this.a, gq3Var));
                return;
            }
            ArrayList U0 = gq3Var.getMessagesController().U0();
            if (xo4Var.e || ((i = xo4Var.a) >= 0 && i < U0.size())) {
                fq3 fq3Var = gq3Var.i0[1];
                fq3Var.h = xo4Var.a;
                fq3Var.setVisibility(0);
                gq3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                gq3Var.r5(false);
                gq3Var.v5(true);
                gq3Var.N5(xo4Var.a, true);
                gq3Var.n3 = z;
            }
        }
    }
}
