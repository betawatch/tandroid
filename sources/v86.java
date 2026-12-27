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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v86 extends d01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public t86 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ne2 n1;
    public r86 o1;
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

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, t86 t86Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    B0(context, j, B1, eVar, i, peer, t86Var);
                    return;
                } else {
                    t86Var.a(kq7.w1(i3).n1(vh7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                }
            }
            df dfVar = new df(3, null, context);
            cgd cgdVar = new cgd();
            cgdVar.peer = kq7.w1(i3).n1(j);
            dfVar.setOnCancelListener(new o86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(cgdVar, new gd5(dfVar, k5Var, t86Var, j, context, eVar, i, peer)), b));
            try {
                dfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, t86 t86Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog z53Var = new z53(eVar, arrayList, j, t86Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(z53Var);
                return;
            } else {
                z53Var.show();
                return;
            }
        }
        v86 v86Var = new v86(context, false);
        v86Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        v86Var.r1 = arrayList2;
        v86Var.A1 = t86Var;
        v86Var.u1 = i;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        v86Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) v86Var.r1.get(i3);
                    if (vh7.F1(peer2) == selfId) {
                        v86Var.w1 = peer2;
                        v86Var.v1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long F1 = vh7.F1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) v86Var.r1.get(i4);
                    if (vh7.F1(peer3) == F1) {
                        v86Var.w1 = peer3;
                        v86Var.v1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                v86Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = v86Var.k1;
            i2 = ord.v0(null, ord.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = ord.v0(null, ord.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            v86Var.l1 = true;
            v86Var.m1 = v0;
            v86Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        v86Var.E(i2);
        if (v86Var.u1 == 0) {
            p86 p86Var = new p86(v86Var, context);
            p86Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(p86Var);
            v86Var.Q = nestedScrollView;
            viewGroup = p86Var;
        } else {
            q86 q86Var = new q86(v86Var, context);
            v86Var.b = q86Var;
            q86Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = v86Var.b;
            int i5 = v86Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = q86Var;
        }
        TLRPC.Chat O0 = kq7.w1(v86Var.a).O0(Long.valueOf(-j));
        r86 r86Var = new r86(v86Var, context);
        v86Var.o1 = r86Var;
        v86Var.getContext();
        r86Var.setLayoutManager(new xh6(v86Var.u1 == 0 ? 0 : 1, false));
        r86Var.setAdapter(new u86(v86Var, context));
        r86Var.setVerticalScrollBarEnabled(false);
        r86Var.setClipToPadding(false);
        r86Var.setEnabled(true);
        r86Var.setSelectorDrawableColor(0);
        qsd.l(r86Var, 21, ord.u5, null);
        r86Var.setOnScrollListener(new s86(v86Var));
        r86Var.setOnItemClickListener(new k0(v86Var, O0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(r86Var, tzg.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            r86Var.setSelectorDrawableColor(0);
            r86Var.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            tj9 tj9Var = new tj9(context);
            tj9Var.setAutoRepeat(true);
            tj9Var.f(R.raw.utyan_schedule, e38.E1, e38.E1, null);
            tj9Var.d();
            viewGroup.addView(tj9Var, tzg.t(e38.p2, e38.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        v86Var.p1 = textView;
        g19.w(textView, 1, 20.0f);
        if (i == 2) {
            qsd.X(textView, ord.Wg, null);
        } else {
            qsd.X(textView, ord.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (yg2.W(O0)) {
                textView.setText(qo6.M0(2131744356, null));
            } else {
                textView.setText(qo6.M0(2131744353, null));
            }
            viewGroup.addView(textView, tzg.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(qo6.M0(2131742831, null));
            } else if (yg2.W(O0)) {
                textView.setText(qo6.M0(2131742921, null));
            } else {
                textView.setText(qo6.M0(2131742813, null));
            }
            viewGroup.addView(textView, tzg.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(v86Var.getContext());
        v86Var.q1 = textView2;
        if (i == 2) {
            qsd.X(textView2, ord.Xg, null);
        } else {
            qsd.X(textView2, ord.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = v86Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long F12 = vh7.F1((TLRPC.Peer) v86Var.r1.get(i6));
            if (F12 < 0) {
                TLRPC.Chat O02 = kq7.w1(v86Var.a).O0(Long.valueOf(-F12));
                if (!yg2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        v86Var.q1.setMovementMethod(new wm((byte) 0));
        qsd.G(v86Var.q1, ord.e5, null);
        byte b = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!yg2.T(O0) || O0.megagroup) {
                sb.append(qo6.M0(2131742778, null));
            } else {
                sb.append(qo6.M0(2131742903, null));
            }
            if (v86Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(qo6.M0(2131742888, null));
            } else {
                v86Var.o1.setVisibility(8);
            }
            v86Var.q1.setText(sb);
            v86Var.q1.setGravity(49);
            viewGroup.addView(v86Var.q1, tzg.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = v86Var.q1;
            if (z) {
                textView3.setText(qo6.M0(2131742776, null));
            } else {
                textView3.setText(qo6.M0(2131742777, null));
            }
            v86Var.q1.setGravity((qo6.a0 ? 5 : 3) | 48);
            viewGroup.addView(v86Var.q1, tzg.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(v86Var.o1, tzg.t(v86Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ne2 ne2Var = new ne2(v86Var, context, false);
        v86Var.n1 = ne2Var;
        ((View) ne2Var.d).setOnClickListener(new j46(v86Var, t86Var, b));
        if (v86Var.u1 == 0) {
            viewGroup.addView(ne2Var, tzg.t(-1, 50, 51, 0, 0, 0, 0));
            ne2 ne2Var2 = new ne2(v86Var, context, true);
            if (yg2.W(O0)) {
                ne2Var2.a(qo6.M0(2131742907, null), false);
            } else {
                ne2Var2.a(qo6.M0(2131742786, null), false);
            }
            ((View) ne2Var2.d).setOnClickListener(new t75(v86Var, (byte) 18));
            viewGroup.addView(ne2Var2, tzg.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(ne2Var, tzg.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        v86Var.C0(O0, false);
        if (eVar == null) {
            v86Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(v86Var);
        }
    }

    public static void z0(Activity activity, long j, k5 k5Var, rs7 rs7Var) {
        int i = E1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            rs7Var.p(B1.size() == 1);
            return;
        }
        df dfVar = new df(3, null, activity);
        cgd cgdVar = new cgd();
        cgdVar.peer = kq7.w1(i2).n1(j);
        dfVar.setOnCancelListener(new o86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(cgdVar, new wv0(dfVar, j, k5Var, rs7Var)), c == true ? 1 : 0));
        try {
            dfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            this.A1.a(inputPeer, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        ne2 ne2Var = this.n1;
        if (this.u1 == 0) {
            if (yg2.W(chat)) {
                ne2Var.a(qo6.a0("VoipChannelStartVoiceChat", null, 2131742900, new Object[0]), z);
                return;
            } else {
                ne2Var.a(qo6.a0("VoipGroupStartVoiceChat", null, 2131742769, new Object[0]), z);
                return;
            }
        }
        long F1 = vh7.F1(this.v1);
        boolean D = dm3.D(F1);
        int i = this.a;
        if (D) {
            ne2Var.a(qo6.a0("VoipGroupContinueAs", null, 2131742836, zfe.k(kq7.w1(i).b2(Long.valueOf(F1)), true)), z);
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-F1));
            ne2Var.a(qo6.a0("VoipGroupContinueAs", null, 2131742836, O0 != null ? O0.title : ""), z);
        }
    }

    public final void D0() {
        r86 r86Var = this.o1;
        if (this.u1 != 0) {
            if (r86Var.getChildCount() <= 0) {
                int paddingTop = r86Var.getPaddingTop();
                this.t1 = paddingTop;
                r86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = r86Var.getChildAt(0);
            yn9 yn9Var = (yn9) r86Var.J(childAt);
            int top = childAt.getTop() - an.M(9.0f);
            if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(an.M(19.0f) + top);
                this.q1.setTranslationY(an.M(56.0f) + top);
                this.t1 = i;
                r86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // d01
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = ord.v0(null, ord.b5, false);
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
            mk4.g(e, true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
