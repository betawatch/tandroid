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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wj3 implements dh4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ gk3 b;

    public wj3(gk3 gk3Var, Context context) {
        this.b = gk3Var;
        this.a = context;
    }

    @Override // dh4
    public final void a(float f) {
        gk3 gk3Var = this.b;
        if (f != 1.0f || gk3Var.f0[1].getVisibility() == 0 || gk3Var.l2) {
            boolean z = gk3Var.k3;
            fk3[] fk3VarArr = gk3Var.f0;
            if (z) {
                fk3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                gk3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * gk3Var.f0[0].getMeasuredWidth()));
            } else {
                fk3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                gk3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - gk3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                fk3[] fk3VarArr2 = gk3Var.f0;
                fk3 fk3Var = fk3VarArr2[0];
                fk3VarArr2[0] = fk3VarArr2[1];
                fk3VarArr2[1] = fk3Var;
                fk3Var.setVisibility(8);
                gk3Var.i5(true);
                gk3Var.o5(false);
                gk3Var.E5(-1, true);
                gk3Var.A0.Q = false;
                gk3Var.L2(gk3Var.f0[0]);
                gk3Var.f0[0].d.getClass();
                gk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // dh4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ke7 ke7Var) {
        boolean c = ke7Var.c();
        gk3 gk3Var = this.b;
        if (c) {
            so4.c1(gk3Var, ke7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
        String M0 = xd6.M0(2131750747, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131750746, null);
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new x72(this, ke7Var, (byte) 27));
        gk3Var.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, gk3Var.getResourceProvider());
        }
    }

    @Override // dh4
    public final void e() {
        this.b.Q4(true, false);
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
    @Override // dh4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(gh4 gh4Var) {
        a aVar;
        ke7 ke7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ke7 ke7Var2;
        ke7 ke7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat M02;
        gk3 gk3Var = this.b;
        if (gk3Var.T0 == 0) {
            aVar = ((e) gk3Var).actionBar;
            if (!aVar.y() && gk3Var.U == 0.0f) {
                jw5 jw5Var = gk3Var.M0;
                if (jw5Var != null && jw5Var.G()) {
                    gk3Var.M0.v();
                    gk3Var.M0 = null;
                    return false;
                }
                if (gh4Var.getId() != gk3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = gk3Var.getMessagesController().T0();
                    int id = gh4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        ke7Var = (ke7) T0.get(gh4Var.getId());
                        z = ke7Var != null;
                        boolean[] zArr = {true};
                        ef7 messagesController = gk3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(gk3Var.Y2) : messagesController.y);
                        if (ke7Var == null) {
                            ke7Var2 = (ke7) gk3Var.getMessagesController().T0().get(gh4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ke7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ke7Var2.a(gk3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ke7Var2.c()) {
                                    if (ke7Var2.i.isEmpty()) {
                                        int i8 = ke7Var2.g;
                                        int i9 = ef7.s5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ke7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ke7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = gk3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && qg4.i0(M02)) {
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
                                    if (!gk3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            ke7Var2 = null;
                        }
                        if (z) {
                            gk3Var.getMessagesController().getClass();
                            if (ke7Var2 != null && (ke7Var2.g & 64) == 0) {
                                ke7Var3 = ke7Var2;
                            }
                            ke7Var3 = null;
                        } else {
                            ArrayList T02 = gk3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((ke7) T02.get(i12)).d()) {
                                    ke7Var3 = (ke7) T02.get(i12);
                                    break;
                                }
                            }
                            ke7Var3 = null;
                        }
                        z4 = ke7Var3 == null && gk3Var.getMessagesController().v0(ke7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        jw5 K = jw5.K(gk3Var, gh4Var);
                        vj3 vj3Var = new vj3((byte) 0);
                        Paint paint = new Paint(1);
                        vj3Var.b = paint;
                        vj3Var.c = new RectF();
                        paint.setColor(gk3Var.getThemedColor(xrb.G8));
                        K.Z(vj3Var);
                        K.l(R.drawable.tabs_reorder, xd6.M0(2131750662, null), new lh3(this, (byte) 8), gk3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750738;
                        } else {
                            i2 = 2131750737;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, xd6.M0(i2, str), new uj3(this, z, ke7Var), false);
                        boolean z7 = ke7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = xd6.M0(2131750652, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = xd6.M0(2131750694, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new jc7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, xd6.M0(2131748428, null), new ie3(this, arrayList, (byte) 6), z6);
                        boolean z9 = ke7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750654;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750658;
                        }
                        K.l(i4, xd6.M0(i5, null), new uj3(this, ke7Var3, z4), z9);
                        K.l(R.drawable.msg_share, qg4.D0((ke7Var2 == null && ke7Var2.e()) ? -1 : 0, xd6.M0(2131748671, null), true), new nv2(this, zArr, ke7Var2, (byte) 6), z2);
                        K.m(R.drawable.msg_delete, new ie3(this, ke7Var, (byte) 7), xd6.M0(2131750744, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(hl.M(-12.0f), hl.M(-4.0f));
                        K.c0();
                        gk3Var.M0 = K;
                        return true;
                    }
                }
                ke7Var = null;
                if (ke7Var != null) {
                }
                boolean[] zArr2 = {true};
                ef7 messagesController2 = gk3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(gk3Var.Y2) : messagesController2.y);
                if (ke7Var == null) {
                }
                if (z) {
                }
                if (ke7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                jw5 K2 = jw5.K(gk3Var, gh4Var);
                vj3 vj3Var2 = new vj3((byte) 0);
                Paint paint2 = new Paint(1);
                vj3Var2.b = paint2;
                vj3Var2.c = new RectF();
                paint2.setColor(gk3Var.getThemedColor(xrb.G8));
                K2.Z(vj3Var2);
                K2.l(R.drawable.tabs_reorder, xd6.M0(2131750662, null), new lh3(this, (byte) 8), gk3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, xd6.M0(i2, str), new uj3(this, z, ke7Var), false);
                if (ke7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new jc7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, xd6.M0(2131748428, null), new ie3(this, arrayList, (byte) 6), z62);
                if (ke7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, xd6.M0(i5, null), new uj3(this, ke7Var3, z4), z9);
                K2.l(R.drawable.msg_share, qg4.D0((ke7Var2 == null && ke7Var2.e()) ? -1 : 0, xd6.M0(2131748671, null), true), new nv2(this, zArr2, ke7Var2, (byte) 6), z2);
                K2.m(R.drawable.msg_delete, new ie3(this, ke7Var, (byte) 7), xd6.M0(2131750744, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(hl.M(-12.0f), hl.M(-4.0f));
                K2.c0();
                gk3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // dh4
    public final boolean i() {
        jw5 jw5Var = this.b.M0;
        return jw5Var != null && jw5Var.G();
    }

    @Override // dh4
    public final void j(int i) {
        c((ke7) this.b.getMessagesController().T0().get(i));
    }

    @Override // dh4
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            fk3[] fk3VarArr = this.b.f0;
            if (i3 >= fk3VarArr.length) {
                return;
            }
            fk3 fk3Var = fk3VarArr[i3];
            int i4 = fk3Var.h;
            if (i4 == i) {
                fk3Var.h = i2;
            } else if (i4 == i2) {
                fk3Var.h = i;
            }
            i3++;
        }
    }

    @Override // dh4
    public final int p(int i) {
        gk3 gk3Var = this.b;
        if (gk3Var.T0 == 3) {
            return 0;
        }
        if (i == gk3Var.A0.getDefaultTabId()) {
            return gk3Var.getMessagesStorage().L;
        }
        ArrayList T0 = gk3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((ke7) gk3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // dh4
    public final void q(eh4 eh4Var, boolean z) {
        int i;
        int i2;
        gk3 gk3Var = this.b;
        int i3 = gk3Var.f0[0].h;
        int i4 = eh4Var.a;
        if (i3 != i4) {
            if (eh4Var.f) {
                gk3Var.A0.n(i4);
                i2 = ((e) gk3Var).currentAccount;
                gk3Var.showDialog(new s66(3, i2, null, this.a, gk3Var));
                return;
            }
            ArrayList T0 = gk3Var.getMessagesController().T0();
            if (eh4Var.e || ((i = eh4Var.a) >= 0 && i < T0.size())) {
                fk3 fk3Var = gk3Var.f0[1];
                fk3Var.h = eh4Var.a;
                fk3Var.setVisibility(0);
                gk3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                gk3Var.i5(false);
                gk3Var.m5(true);
                gk3Var.E5(eh4Var.a, true);
                gk3Var.k3 = z;
            }
        }
    }
}
