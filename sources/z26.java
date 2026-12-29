// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z26 extends dz0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public y26 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public gc2 n1;
    public ov o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public ukc v1;
    public ukc w1;
    public g8c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, j5 j5Var, e eVar, int i, ukc ukcVar, y26 y26Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = j5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    B0(context, j, B1, eVar, i, ukcVar, y26Var);
                    return;
                } else {
                    y26Var.a(mk7.w1(i3).n1(dc7.G1((ukc) B1.get(0))), false, false, false);
                    return;
                }
            }
            ze zeVar = new ze(3, null, context);
            xae xaeVar = new xae();
            xaeVar.peer = mk7.w1(i3).n1(j);
            zeVar.setOnCancelListener(new x26(j5Var, ConnectionsManager.getInstance(i3).sendRequest(xaeVar, new e95(zeVar, j5Var, y26Var, j, context, eVar, i, ukcVar)), b));
            try {
                zeVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, ukc ukcVar, y26 y26Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog d33Var = new d33(eVar, arrayList, j, y26Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(d33Var);
                return;
            } else {
                d33Var.show();
                return;
            }
        }
        z26 z26Var = new z26(context, false);
        z26Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        z26Var.r1 = arrayList2;
        z26Var.A1 = y26Var;
        z26Var.u1 = i;
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        z26Var.k1 = e;
        byte b = 2;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    ukc ukcVar2 = (ukc) z26Var.r1.get(i3);
                    if (dc7.G1(ukcVar2) == selfId) {
                        z26Var.w1 = ukcVar2;
                        z26Var.v1 = ukcVar2;
                        break;
                    }
                    i3++;
                }
            } else if (ukcVar != null) {
                long G1 = dc7.G1(ukcVar);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    ukc ukcVar3 = (ukc) z26Var.r1.get(i4);
                    if (dc7.G1(ukcVar3) == G1) {
                        z26Var.w1 = ukcVar3;
                        z26Var.v1 = ukcVar3;
                        break;
                    }
                    i4++;
                }
            } else {
                z26Var.v1 = (ukc) arrayList2.get(0);
            }
            Drawable drawable = z26Var.k1;
            i2 = yle.v0(null, yle.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = yle.v0(null, yle.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            z26Var.l1 = true;
            z26Var.m1 = v0;
            z26Var.v1 = (ukc) arrayList2.get(0);
            i2 = v0;
        }
        z26Var.E(i2);
        if (z26Var.u1 == 0) {
            bk bkVar = new bk(z26Var, context);
            bkVar.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(bkVar);
            z26Var.Q = nestedScrollView;
            viewGroup = bkVar;
        } else {
            tx5 tx5Var = new tx5(b, context, z26Var);
            z26Var.b = tx5Var;
            tx5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = z26Var.b;
            int i5 = z26Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = tx5Var;
        }
        bxb O0 = mk7.w1(z26Var.a).O0(Long.valueOf(-j));
        ov ovVar = new ov((byte) 26, context, (Object) z26Var);
        z26Var.o1 = ovVar;
        z26Var.getContext();
        ovVar.setLayoutManager(new xb6(z26Var.u1 == 0 ? 0 : 1, false));
        ovVar.setAdapter(new n82(z26Var, context, (byte) 9));
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        ovVar.setEnabled(true);
        ovVar.setSelectorDrawableColor(0);
        ane.l(ovVar, 21, yle.u5, null);
        ovVar.setOnScrollListener(new fq2(z26Var, (byte) 25));
        ovVar.setOnItemClickListener(new k0(z26Var, O0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(ovVar, euh.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            ovVar.setSelectorDrawableColor(0);
            ovVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            lc9 lc9Var = new lc9(context);
            lc9Var.setAutoRepeat(true);
            lc9Var.f(R.raw.utyan_schedule, ex7.E1, ex7.E1, null);
            lc9Var.d();
            viewGroup.addView(lc9Var, euh.t(ex7.p2, ex7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        z26Var.p1 = textView;
        nu8.w(textView, 1, 20.0f);
        if (i == 2) {
            ane.X(textView, yle.Wg, null);
        } else {
            ane.X(textView, yle.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (qe2.W(O0)) {
                textView.setText(fj6.M0(2131744323, null));
            } else {
                textView.setText(fj6.M0(2131744320, null));
            }
            viewGroup.addView(textView, euh.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(fj6.M0(2131742796, null));
            } else if (qe2.W(O0)) {
                textView.setText(fj6.M0(2131742886, null));
            } else {
                textView.setText(fj6.M0(2131742778, null));
            }
            viewGroup.addView(textView, euh.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(z26Var.getContext());
        z26Var.q1 = textView2;
        if (i == 2) {
            ane.X(textView2, yle.Xg, null);
        } else {
            ane.X(textView2, yle.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = z26Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long G12 = dc7.G1((ukc) z26Var.r1.get(i6));
            if (G12 < 0) {
                bxb O02 = mk7.w1(z26Var.a).O0(Long.valueOf(-G12));
                if (!qe2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        z26Var.q1.setMovementMethod(new jm((byte) 0));
        ane.G(z26Var.q1, yle.e5, null);
        byte b2 = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!qe2.T(O0) || O0.megagroup) {
                sb.append(fj6.M0(2131742743, null));
            } else {
                sb.append(fj6.M0(2131742868, null));
            }
            if (z26Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(fj6.M0(2131742853, null));
            } else {
                z26Var.o1.setVisibility(8);
            }
            z26Var.q1.setText(sb);
            z26Var.q1.setGravity(49);
            viewGroup.addView(z26Var.q1, euh.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = z26Var.q1;
            if (z) {
                textView3.setText(fj6.M0(2131742741, null));
            } else {
                textView3.setText(fj6.M0(2131742742, null));
            }
            z26Var.q1.setGravity((fj6.a0 ? 5 : 3) | 48);
            viewGroup.addView(z26Var.q1, euh.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(z26Var.o1, euh.t(z26Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        gc2 gc2Var = new gc2(z26Var, context, false);
        z26Var.n1 = gc2Var;
        ((View) gc2Var.d).setOnClickListener(new wy5(z26Var, y26Var, b2));
        if (z26Var.u1 == 0) {
            viewGroup.addView(gc2Var, euh.t(-1, 50, 51, 0, 0, 0, 0));
            gc2 gc2Var2 = new gc2(z26Var, context, true);
            if (qe2.W(O0)) {
                gc2Var2.a(fj6.M0(2131742872, null), false);
            } else {
                gc2Var2.a(fj6.M0(2131742751, null), false);
            }
            ((View) gc2Var2.d).setOnClickListener(new t35(z26Var, (byte) 18));
            viewGroup.addView(gc2Var2, euh.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(gc2Var, euh.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        z26Var.C0(O0, false);
        if (eVar == null) {
            z26Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(z26Var);
        }
    }

    public static void z0(Activity activity, long j, j5 j5Var, tm7 tm7Var) {
        int i = E1;
        int i2 = j5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            tm7Var.n(B1.size() == 1);
            return;
        }
        ze zeVar = new ze(3, null, activity);
        xae xaeVar = new xae();
        xaeVar.peer = mk7.w1(i2).n1(j);
        zeVar.setOnCancelListener(new x26(j5Var, ConnectionsManager.getInstance(i2).sendRequest(xaeVar, new wu0(zeVar, j, j5Var, tm7Var)), c == true ? 1 : 0));
        try {
            zeVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // dz0
    public final void C() {
        super.C();
        g8c g8cVar = this.x1;
        if (g8cVar != null) {
            this.A1.a(g8cVar, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0(bxb bxbVar, boolean z) {
        gc2 gc2Var = this.n1;
        if (this.u1 == 0) {
            if (qe2.W(bxbVar)) {
                gc2Var.a(fj6.a0("VoipChannelStartVoiceChat", null, 2131742865, new Object[0]), z);
                return;
            } else {
                gc2Var.a(fj6.a0("VoipGroupStartVoiceChat", null, 2131742734, new Object[0]), z);
                return;
            }
        }
        long G1 = dc7.G1(this.v1);
        boolean D = gj3.D(G1);
        int i = this.a;
        if (D) {
            gc2Var.a(fj6.a0("VoipGroupContinueAs", null, 2131742801, faf.k(mk7.w1(i).b2(Long.valueOf(G1)), true)), z);
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-G1));
            gc2Var.a(fj6.a0("VoipGroupContinueAs", null, 2131742801, O0 != null ? O0.title : ""), z);
        }
    }

    public final void D0() {
        ov ovVar = this.o1;
        if (this.u1 != 0) {
            if (ovVar.getChildCount() <= 0) {
                int paddingTop = ovVar.getPaddingTop();
                this.t1 = paddingTop;
                ovVar.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = ovVar.getChildAt(0);
            mg9 mg9Var = (mg9) ovVar.J(childAt);
            int top = childAt.getTop() - nm.M(9.0f);
            if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(nm.M(19.0f) + top);
                this.q1.setTranslationY(nm.M(56.0f) + top);
                this.t1 = i;
                ovVar.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // dz0
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = yle.v0(null, yle.b5, false);
            if (!this.l1 || (drawable = this.k1) == null || v0 == this.m1) {
                return;
            }
            this.m1 = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}
