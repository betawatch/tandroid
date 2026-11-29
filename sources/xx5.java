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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xx5 extends my0 {
    public static ArrayList C1;
    public static long D1;
    public static long E1;
    public static int F1;
    public boolean A1;
    public vx5 B1;
    public Drawable l1;
    public boolean m1;
    public int n1;
    public tb2 o1;
    public tx5 p1;
    public TextView q1;
    public TextView r1;
    public ArrayList s1;
    public boolean t1;
    public int u1;
    public int v1;
    public TLRPC.Peer w1;
    public TLRPC.Peer x1;
    public TLRPC.InputPeer y1;
    public boolean z1;

    public static void E0(Activity activity, long j, k5 k5Var, fh7 fh7Var) {
        int i = F1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 240000) {
            fh7Var.A(C1.size() == 1);
            return;
        }
        ie ieVar = new ie(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ye7.t1(i2).k1(j);
        ieVar.setOnCancelListener(new px5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new fu0(ieVar, j, k5Var, fh7Var)), c == true ? 1 : 0));
        try {
            ieVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void F0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, vx5 vx5Var) {
        if (context != null) {
            int i2 = F1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 300000) {
                if (C1.size() != 1 || i == 0) {
                    G0(context, j, C1, eVar, i, peer, vx5Var);
                    return;
                } else {
                    vx5Var.a(ye7.t1(i3).k1(s67.B1((TLRPC.Peer) C1.get(0))), false, false, false);
                    return;
                }
            }
            ie ieVar = new ie(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ye7.t1(i3).k1(j);
            ieVar.setOnCancelListener(new px5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new i35(ieVar, k5Var, vx5Var, j, context, eVar, i, peer)), b));
            try {
                ieVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void G0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, vx5 vx5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog n23Var = new n23(eVar, arrayList, j, vx5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(n23Var);
                return;
            } else {
                n23Var.show();
                return;
            }
        }
        byte b = 0;
        xx5 xx5Var = new xx5(context, false);
        xx5Var.w0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        xx5Var.s1 = arrayList2;
        xx5Var.B1 = vx5Var;
        xx5Var.v1 = i;
        Drawable e = b10.e(context, R.drawable.sheet_shadow_round);
        xx5Var.l1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) xx5Var.s1.get(i3);
                    if (s67.B1(peer2) == selfId) {
                        xx5Var.x1 = peer2;
                        xx5Var.w1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B1 = s67.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) xx5Var.s1.get(i4);
                    if (s67.B1(peer3) == B1) {
                        xx5Var.x1 = peer3;
                        xx5Var.w1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                xx5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = xx5Var.l1;
            i2 = brb.w0(null, brb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = brb.w0(null, brb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            xx5Var.m1 = true;
            xx5Var.n1 = w0;
            xx5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        xx5Var.K(i2);
        if (xx5Var.v1 == 0) {
            rx5 rx5Var = new rx5(xx5Var, context);
            rx5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(rx5Var);
            xx5Var.O = nestedScrollView;
            viewGroup = rx5Var;
        } else {
            sx5 sx5Var = new sx5(xx5Var, context);
            xx5Var.b = sx5Var;
            sx5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = xx5Var.b;
            int i5 = xx5Var.u0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = sx5Var;
        }
        TLRPC.Chat N0 = ye7.t1(xx5Var.a).N0(Long.valueOf(-j));
        tx5 tx5Var = new tx5(xx5Var, context);
        xx5Var.p1 = tx5Var;
        xx5Var.getContext();
        tx5Var.setLayoutManager(new v66(xx5Var.v1 == 0 ? 0 : 1, false));
        tx5Var.setAdapter(new wx5(xx5Var, context));
        tx5Var.setVerticalScrollBarEnabled(false);
        tx5Var.setClipToPadding(false);
        tx5Var.setEnabled(true);
        tx5Var.setSelectorDrawableColor(0);
        asb.l(tx5Var, 21, brb.A5, null);
        tx5Var.setOnScrollListener(new ux5(xx5Var));
        tx5Var.setOnItemClickListener(new l0(xx5Var, N0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(tx5Var, dve.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            tx5Var.setSelectorDrawableColor(0);
            tx5Var.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
            t49 t49Var = new t49(context);
            t49Var.setAutoRepeat(true);
            t49Var.f(R.raw.utyan_schedule, op7.E1, op7.E1, null);
            t49Var.d();
            viewGroup.addView(t49Var, dve.t(op7.p2, op7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        xx5Var.q1 = textView;
        um8.v(textView, 1, 20.0f);
        if (i == 2) {
            asb.X(textView, brb.eh, null);
        } else {
            asb.X(textView, brb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (de2.W(N0)) {
                textView.setText(nd6.M0(2131744528, null));
            } else {
                textView.setText(nd6.M0(2131744525, null));
            }
            viewGroup.addView(textView, dve.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(nd6.M0(2131743006, null));
            } else if (de2.W(N0)) {
                textView.setText(nd6.M0(2131743096, null));
            } else {
                textView.setText(nd6.M0(2131742988, null));
            }
            viewGroup.addView(textView, dve.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(xx5Var.getContext());
        xx5Var.r1 = textView2;
        if (i == 2) {
            asb.X(textView2, brb.fh, null);
        } else {
            asb.X(textView2, brb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = xx5Var.s1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B12 = s67.B1((TLRPC.Peer) xx5Var.s1.get(i6));
            if (B12 < 0) {
                TLRPC.Chat N02 = ye7.t1(xx5Var.a).N0(Long.valueOf(-B12));
                if (!de2.T(N02) || N02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        xx5Var.r1.setMovementMethod(new dm((byte) 0));
        asb.G(xx5Var.r1, brb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!de2.T(N0) || N0.megagroup) {
                sb.append(nd6.M0(2131742953, null));
            } else {
                sb.append(nd6.M0(2131743078, null));
            }
            if (xx5Var.s1.size() > 1) {
                sb.append("\n\n");
                sb.append(nd6.M0(2131743063, null));
            } else {
                xx5Var.p1.setVisibility(8);
            }
            xx5Var.r1.setText(sb);
            xx5Var.r1.setGravity(49);
            viewGroup.addView(xx5Var.r1, dve.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = xx5Var.r1;
            if (z) {
                textView3.setText(nd6.M0(2131742951, null));
            } else {
                textView3.setText(nd6.M0(2131742952, null));
            }
            xx5Var.r1.setGravity((nd6.a0 ? 5 : 3) | 48);
            viewGroup.addView(xx5Var.r1, dve.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(xx5Var.p1, dve.t(xx5Var.s1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        tb2 tb2Var = new tb2(xx5Var, context, false);
        xx5Var.o1 = tb2Var;
        ((View) tb2Var.d).setOnClickListener(new qx5(xx5Var, vx5Var, b));
        if (xx5Var.v1 == 0) {
            viewGroup.addView(tb2Var, dve.t(-1, 50, 51, 0, 0, 0, 0));
            tb2 tb2Var2 = new tb2(xx5Var, context, true);
            if (de2.W(N0)) {
                tb2Var2.a(nd6.M0(2131743082, null), false);
            } else {
                tb2Var2.a(nd6.M0(2131742961, null), false);
            }
            ((View) tb2Var2.d).setOnClickListener(new fc5(xx5Var, (byte) 13));
            viewGroup.addView(tb2Var2, dve.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(tb2Var, dve.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        xx5Var.H0(N0, false);
        if (eVar == null) {
            xx5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(xx5Var);
        }
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    @Override // my0
    public final void H() {
        super.H();
        TLRPC.InputPeer inputPeer = this.y1;
        if (inputPeer != null) {
            this.B1.a(inputPeer, this.s1.size() > 1, this.z1, false);
        }
    }

    public final void H0(TLRPC.Chat chat, boolean z) {
        tb2 tb2Var = this.o1;
        if (this.v1 == 0) {
            if (de2.W(chat)) {
                tb2Var.a(nd6.a0("VoipChannelStartVoiceChat", null, 2131743075, new Object[0]), z);
                return;
            } else {
                tb2Var.a(nd6.a0("VoipGroupStartVoiceChat", null, 2131742944, new Object[0]), z);
                return;
            }
        }
        long B1 = s67.B1(this.w1);
        boolean D = fh3.D(B1);
        int i = this.a;
        if (D) {
            tb2Var.a(nd6.a0("VoipGroupContinueAs", null, 2131743011, nec.k(ye7.t1(i).Y1(Long.valueOf(B1)), true)), z);
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-B1));
            tb2Var.a(nd6.a0("VoipGroupContinueAs", null, 2131743011, N0 != null ? N0.title : ""), z);
        }
    }

    public final void I0() {
        tx5 tx5Var = this.p1;
        if (this.v1 != 0) {
            if (tx5Var.getChildCount() <= 0) {
                int paddingTop = tx5Var.getPaddingTop();
                this.u1 = paddingTop;
                tx5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = tx5Var.getChildAt(0);
            e99 e99Var = (e99) tx5Var.H(childAt);
            int top = childAt.getTop() - hm.L(9.0f);
            if (top > 0 && e99Var != null && e99Var.b() == 0) {
                i = top;
            }
            if (this.u1 != i) {
                this.q1.setTranslationY(hm.L(19.0f) + top);
                this.r1.setTranslationY(hm.L(56.0f) + top);
                this.u1 = i;
                tx5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // my0
    public final void q0() {
        Drawable drawable;
        super.q0();
        try {
            int w0 = brb.w0(null, brb.h5, false);
            if (!this.m1 || (drawable = this.l1) == null || w0 == this.n1) {
                return;
            }
            this.n1 = w0;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
