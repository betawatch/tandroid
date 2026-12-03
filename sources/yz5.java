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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yz5 extends ky0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public ec2 k1;
    public uz5 l1;
    public TextView m1;
    public TextView n1;
    public ArrayList o1;
    public boolean p1;
    public int q1;
    public int r1;
    public TLRPC.Peer s1;
    public TLRPC.Peer t1;
    public TLRPC.InputPeer u1;
    public boolean v1;
    public boolean w1;
    public wz5 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, wz5 wz5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog e33Var = new e33(eVar, arrayList, j, wz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(e33Var);
                return;
            } else {
                e33Var.show();
                return;
            }
        }
        byte b = 0;
        yz5 yz5Var = new yz5(context, false);
        yz5Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        yz5Var.o1 = arrayList2;
        yz5Var.x1 = wz5Var;
        yz5Var.r1 = i;
        Drawable e = z00.e(context, R.drawable.sheet_shadow_round);
        yz5Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) yz5Var.o1.get(i3);
                    if (t87.B1(peer2) == selfId) {
                        yz5Var.t1 = peer2;
                        yz5Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B12 = t87.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) yz5Var.o1.get(i4);
                    if (t87.B1(peer3) == B12) {
                        yz5Var.t1 = peer3;
                        yz5Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                yz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = yz5Var.h1;
            i2 = xtb.w0(null, xtb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = xtb.w0(null, xtb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            yz5Var.i1 = true;
            yz5Var.j1 = w0;
            yz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        yz5Var.H(i2);
        if (yz5Var.r1 == 0) {
            sz5 sz5Var = new sz5(yz5Var, context);
            sz5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(sz5Var);
            yz5Var.N = nestedScrollView;
            viewGroup = sz5Var;
        } else {
            tz5 tz5Var = new tz5(yz5Var, context);
            yz5Var.b = tz5Var;
            tz5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = yz5Var.b;
            int i5 = yz5Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = tz5Var;
        }
        TLRPC.Chat M0 = zg7.s1(yz5Var.a).M0(Long.valueOf(-j));
        uz5 uz5Var = new uz5(yz5Var, context);
        yz5Var.l1 = uz5Var;
        yz5Var.getContext();
        uz5Var.setLayoutManager(new v86(yz5Var.r1 == 0 ? 0 : 1, false));
        uz5Var.setAdapter(new xz5(yz5Var, context));
        uz5Var.setVerticalScrollBarEnabled(false);
        uz5Var.setClipToPadding(false);
        uz5Var.setEnabled(true);
        uz5Var.setSelectorDrawableColor(0);
        vub.l(uz5Var, 21, xtb.A5, null);
        uz5Var.setOnScrollListener(new vz5(yz5Var));
        uz5Var.setOnItemClickListener(new l0(yz5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(uz5Var, tye.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            uz5Var.setSelectorDrawableColor(0);
            uz5Var.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            o79 o79Var = new o79(context);
            o79Var.setAutoRepeat(true);
            o79Var.f(R.raw.utyan_schedule, es7.E1, es7.E1, null);
            o79Var.d();
            viewGroup.addView(o79Var, tye.t(es7.p2, es7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        yz5Var.m1 = textView;
        op8.v(textView, 1, 20.0f);
        if (i == 2) {
            vub.X(textView, xtb.eh, null);
        } else {
            vub.X(textView, xtb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ne2.W(M0)) {
                textView.setText(pf6.M0(2131744546, null));
            } else {
                textView.setText(pf6.M0(2131744543, null));
            }
            viewGroup.addView(textView, tye.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(pf6.M0(2131743024, null));
            } else if (ne2.W(M0)) {
                textView.setText(pf6.M0(2131743114, null));
            } else {
                textView.setText(pf6.M0(2131743006, null));
            }
            viewGroup.addView(textView, tye.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(yz5Var.getContext());
        yz5Var.n1 = textView2;
        if (i == 2) {
            vub.X(textView2, xtb.fh, null);
        } else {
            vub.X(textView2, xtb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = yz5Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B13 = t87.B1((TLRPC.Peer) yz5Var.o1.get(i6));
            if (B13 < 0) {
                TLRPC.Chat M02 = zg7.s1(yz5Var.a).M0(Long.valueOf(-B13));
                if (!ne2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        yz5Var.n1.setMovementMethod(new kl((byte) 0));
        vub.G(yz5Var.n1, xtb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!ne2.T(M0) || M0.megagroup) {
                sb.append(pf6.M0(2131742971, null));
            } else {
                sb.append(pf6.M0(2131743096, null));
            }
            if (yz5Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(pf6.M0(2131743081, null));
            } else {
                yz5Var.l1.setVisibility(8);
            }
            yz5Var.n1.setText(sb);
            yz5Var.n1.setGravity(49);
            viewGroup.addView(yz5Var.n1, tye.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = yz5Var.n1;
            if (z) {
                textView3.setText(pf6.M0(2131742969, null));
            } else {
                textView3.setText(pf6.M0(2131742970, null));
            }
            yz5Var.n1.setGravity((pf6.a0 ? 5 : 3) | 48);
            viewGroup.addView(yz5Var.n1, tye.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(yz5Var.l1, tye.t(yz5Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ec2 ec2Var = new ec2(yz5Var, context, false);
        yz5Var.k1 = ec2Var;
        ((View) ec2Var.d).setOnClickListener(new rz5(yz5Var, wz5Var, b));
        if (yz5Var.r1 == 0) {
            viewGroup.addView(ec2Var, tye.t(-1, 50, 51, 0, 0, 0, 0));
            ec2 ec2Var2 = new ec2(yz5Var, context, true);
            if (ne2.W(M0)) {
                ec2Var2.a(pf6.M0(2131743100, null), false);
            } else {
                ec2Var2.a(pf6.M0(2131742979, null), false);
            }
            ((View) ec2Var2.d).setOnClickListener(new ne5(yz5Var, (byte) 12));
            viewGroup.addView(ec2Var2, tye.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(ec2Var, tye.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        yz5Var.B0(M0, false);
        if (eVar == null) {
            yz5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(yz5Var);
        }
    }

    public static void y0(Activity activity, long j, k5 k5Var, gj7 gj7Var) {
        int i = B1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            gj7Var.i(y1.size() == 1);
            return;
        }
        pd pdVar = new pd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = zg7.s1(i2).j1(j);
        pdVar.setOnCancelListener(new qz5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new du0(pdVar, j, k5Var, gj7Var)), c == true ? 1 : 0));
        try {
            pdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, wz5 wz5Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    A0(context, j, y1, eVar, i, peer, wz5Var);
                    return;
                } else {
                    wz5Var.a(zg7.s1(i3).j1(t87.B1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            pd pdVar = new pd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = zg7.s1(i3).j1(j);
            pdVar.setOnCancelListener(new qz5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new a55(pdVar, k5Var, wz5Var, j, context, eVar, i, peer)), b));
            try {
                pdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        ec2 ec2Var = this.k1;
        if (this.r1 == 0) {
            if (ne2.W(chat)) {
                ec2Var.a(pf6.a0("VoipChannelStartVoiceChat", null, 2131743093, new Object[0]), z);
                return;
            } else {
                ec2Var.a(pf6.a0("VoipGroupStartVoiceChat", null, 2131742962, new Object[0]), z);
                return;
            }
        }
        long B12 = t87.B1(this.s1);
        boolean D = uh3.D(B12);
        int i = this.a;
        if (D) {
            ec2Var.a(pf6.a0("VoipGroupContinueAs", null, 2131743029, mhc.k(zg7.s1(i).X1(Long.valueOf(B12)), true)), z);
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-B12));
            ec2Var.a(pf6.a0("VoipGroupContinueAs", null, 2131743029, M0 != null ? M0.title : ""), z);
        }
    }

    public final void C0() {
        uz5 uz5Var = this.l1;
        if (this.r1 != 0) {
            if (uz5Var.getChildCount() <= 0) {
                int paddingTop = uz5Var.getPaddingTop();
                this.q1 = paddingTop;
                uz5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = uz5Var.getChildAt(0);
            wb9 wb9Var = (wb9) uz5Var.H(childAt);
            int top = childAt.getTop() - ol.M(9.0f);
            if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(ol.M(19.0f) + top);
                this.n1.setTranslationY(ol.M(56.0f) + top);
                this.q1 = i;
                uz5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // ky0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            this.x1.a(inputPeer, this.o1.size() > 1, this.v1, false);
        }
    }

    @Override // ky0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int w0 = xtb.w0(null, xtb.h5, false);
            if (!this.i1 || (drawable = this.h1) == null || w0 == this.j1) {
                return;
            }
            this.j1 = w0;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }
}
