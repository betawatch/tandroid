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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v76 extends jz0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public t76 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ud2 n1;
    public r76 o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public TLRPC.Peer v1;
    public TLRPC.Peer w1;
    public TLRPC.InputPeer x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, t76 t76Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog e53Var = new e53(eVar, arrayList, j, t76Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(e53Var);
                return;
            } else {
                e53Var.show();
                return;
            }
        }
        v76 v76Var = new v76(context, false);
        v76Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        v76Var.r1 = arrayList2;
        v76Var.A1 = t76Var;
        v76Var.u1 = i;
        Drawable e = y40.e(context, R.drawable.sheet_shadow_round);
        v76Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) v76Var.r1.get(i3);
                    if (ug7.C1(peer2) == selfId) {
                        v76Var.w1 = peer2;
                        v76Var.v1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C12 = ug7.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) v76Var.r1.get(i4);
                    if (ug7.C1(peer3) == C12) {
                        v76Var.w1 = peer3;
                        v76Var.v1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                v76Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = v76Var.k1;
            i2 = j6c.v0(null, j6c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = j6c.v0(null, j6c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            v76Var.l1 = true;
            v76Var.m1 = v0;
            v76Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        v76Var.E(i2);
        if (v76Var.u1 == 0) {
            p76 p76Var = new p76(v76Var, context);
            p76Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(p76Var);
            v76Var.Q = nestedScrollView;
            viewGroup = p76Var;
        } else {
            q76 q76Var = new q76(v76Var, context);
            v76Var.b = q76Var;
            q76Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = v76Var.b;
            int i5 = v76Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = q76Var;
        }
        TLRPC.Chat M0 = ep7.s1(v76Var.a).M0(Long.valueOf(-j));
        r76 r76Var = new r76(v76Var, context);
        v76Var.o1 = r76Var;
        v76Var.getContext();
        r76Var.setLayoutManager(new ug6(v76Var.u1 == 0 ? 0 : 1, false));
        r76Var.setAdapter(new u76(v76Var, context));
        r76Var.setVerticalScrollBarEnabled(false);
        r76Var.setClipToPadding(false);
        r76Var.setEnabled(true);
        r76Var.setSelectorDrawableColor(0);
        m7c.l(r76Var, 21, j6c.u5, null);
        r76Var.setOnScrollListener(new s76(v76Var));
        r76Var.setOnItemClickListener(new k0(v76Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(r76Var, zdf.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            r76Var.setSelectorDrawableColor(0);
            r76Var.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            ei9 ei9Var = new ei9(context);
            ei9Var.setAutoRepeat(true);
            ei9Var.f(R.raw.utyan_schedule, v18.E1, v18.E1, null);
            ei9Var.d();
            viewGroup.addView(ei9Var, zdf.t(v18.p2, v18.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        v76Var.p1 = textView;
        wz8.w(textView, 1, 20.0f);
        if (i == 2) {
            m7c.X(textView, j6c.Wg, null);
        } else {
            m7c.X(textView, j6c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (dg2.W(M0)) {
                textView.setText(on6.M0(2131744427, null));
            } else {
                textView.setText(on6.M0(2131744424, null));
            }
            viewGroup.addView(textView, zdf.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(on6.M0(2131742904, null));
            } else if (dg2.W(M0)) {
                textView.setText(on6.M0(2131742994, null));
            } else {
                textView.setText(on6.M0(2131742886, null));
            }
            viewGroup.addView(textView, zdf.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(v76Var.getContext());
        v76Var.q1 = textView2;
        if (i == 2) {
            m7c.X(textView2, j6c.Xg, null);
        } else {
            m7c.X(textView2, j6c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = v76Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C13 = ug7.C1((TLRPC.Peer) v76Var.r1.get(i6));
            if (C13 < 0) {
                TLRPC.Chat M02 = ep7.s1(v76Var.a).M0(Long.valueOf(-C13));
                if (!dg2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        v76Var.q1.setMovementMethod(new yl((byte) 0));
        m7c.G(v76Var.q1, j6c.e5, null);
        byte b = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!dg2.T(M0) || M0.megagroup) {
                sb.append(on6.M0(2131742851, null));
            } else {
                sb.append(on6.M0(2131742976, null));
            }
            if (v76Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(on6.M0(2131742961, null));
            } else {
                v76Var.o1.setVisibility(8);
            }
            v76Var.q1.setText(sb);
            v76Var.q1.setGravity(49);
            viewGroup.addView(v76Var.q1, zdf.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = v76Var.q1;
            if (z) {
                textView3.setText(on6.M0(2131742849, null));
            } else {
                textView3.setText(on6.M0(2131742850, null));
            }
            v76Var.q1.setGravity((on6.a0 ? 5 : 3) | 48);
            viewGroup.addView(v76Var.q1, zdf.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(v76Var.o1, zdf.t(v76Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ud2 ud2Var = new ud2(v76Var, context, false);
        v76Var.n1 = ud2Var;
        ((View) ud2Var.d).setOnClickListener(new k36(v76Var, t76Var, b));
        if (v76Var.u1 == 0) {
            viewGroup.addView(ud2Var, zdf.t(-1, 50, 51, 0, 0, 0, 0));
            ud2 ud2Var2 = new ud2(v76Var, context, true);
            if (dg2.W(M0)) {
                ud2Var2.a(on6.M0(2131742980, null), false);
            } else {
                ud2Var2.a(on6.M0(2131742859, null), false);
            }
            ((View) ud2Var2.d).setOnClickListener(new ck5(v76Var, (byte) 16));
            viewGroup.addView(ud2Var2, zdf.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(ud2Var, zdf.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        v76Var.B0(M0, false);
        if (eVar == null) {
            v76Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(v76Var);
        }
    }

    public static void x0(Activity activity, long j, k5 k5Var, jr7 jr7Var) {
        int i = E1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            jr7Var.m(B1.size() == 1);
            return;
        }
        ee eeVar = new ee(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ep7.s1(i2).j1(j);
        eeVar.setOnCancelListener(new o76(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new cv0(eeVar, j, k5Var, jr7Var)), c == true ? 1 : 0));
        try {
            eeVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void y0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, t76 t76Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    A0(context, j, B1, eVar, i, peer, t76Var);
                    return;
                } else {
                    t76Var.a(ep7.s1(i3).j1(ug7.C1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                }
            }
            ee eeVar = new ee(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ep7.s1(i3).j1(j);
            eeVar.setOnCancelListener(new o76(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new cc5(eeVar, k5Var, t76Var, j, context, eVar, i, peer)), b));
            try {
                eeVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        ud2 ud2Var = this.n1;
        if (this.u1 == 0) {
            if (dg2.W(chat)) {
                ud2Var.a(on6.a0("VoipChannelStartVoiceChat", null, 2131742973, new Object[0]), z);
                return;
            } else {
                ud2Var.a(on6.a0("VoipGroupStartVoiceChat", null, 2131742842, new Object[0]), z);
                return;
            }
        }
        long C12 = ug7.C1(this.v1);
        boolean D = gl3.D(C12);
        int i = this.a;
        if (D) {
            ud2Var.a(on6.a0("VoipGroupContinueAs", null, 2131742909, muc.k(ep7.s1(i).X1(Long.valueOf(C12)), true)), z);
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-C12));
            ud2Var.a(on6.a0("VoipGroupContinueAs", null, 2131742909, M0 != null ? M0.title : ""), z);
        }
    }

    @Override // jz0
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            this.A1.a(inputPeer, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0() {
        r76 r76Var = this.o1;
        if (this.u1 != 0) {
            if (r76Var.getChildCount() <= 0) {
                int paddingTop = r76Var.getPaddingTop();
                this.t1 = paddingTop;
                r76Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = r76Var.getChildAt(0);
            lm9 lm9Var = (lm9) r76Var.J(childAt);
            int top = childAt.getTop() - cm.M(9.0f);
            if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(cm.M(19.0f) + top);
                this.q1.setTranslationY(cm.M(56.0f) + top);
                this.t1 = i;
                r76Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // jz0
    public final void k0() {
        Drawable drawable;
        super.k0();
        try {
            int v0 = j6c.v0(null, j6c.b5, false);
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
            pj4.g(e, true);
        }
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}
