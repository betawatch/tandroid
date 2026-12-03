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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zz5 extends ly0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public fc2 k1;
    public vz5 l1;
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
    public xz5 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, xz5 xz5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog f33Var = new f33(eVar, arrayList, j, xz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(f33Var);
                return;
            } else {
                f33Var.show();
                return;
            }
        }
        byte b = 0;
        zz5 zz5Var = new zz5(context, false);
        zz5Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        zz5Var.o1 = arrayList2;
        zz5Var.x1 = xz5Var;
        zz5Var.r1 = i;
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        zz5Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) zz5Var.o1.get(i3);
                    if (u87.C1(peer2) == selfId) {
                        zz5Var.t1 = peer2;
                        zz5Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = u87.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) zz5Var.o1.get(i4);
                    if (u87.C1(peer3) == C1) {
                        zz5Var.t1 = peer3;
                        zz5Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                zz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = zz5Var.h1;
            i2 = wtb.w0(null, wtb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = wtb.w0(null, wtb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            zz5Var.i1 = true;
            zz5Var.j1 = w0;
            zz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        zz5Var.H(i2);
        if (zz5Var.r1 == 0) {
            tz5 tz5Var = new tz5(zz5Var, context);
            tz5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(tz5Var);
            zz5Var.N = nestedScrollView;
            viewGroup = tz5Var;
        } else {
            uz5 uz5Var = new uz5(zz5Var, context);
            zz5Var.b = uz5Var;
            uz5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = zz5Var.b;
            int i5 = zz5Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = uz5Var;
        }
        TLRPC.Chat M0 = ah7.s1(zz5Var.a).M0(Long.valueOf(-j));
        vz5 vz5Var = new vz5(zz5Var, context);
        zz5Var.l1 = vz5Var;
        zz5Var.getContext();
        vz5Var.setLayoutManager(new w86(zz5Var.r1 == 0 ? 0 : 1, false));
        vz5Var.setAdapter(new yz5(zz5Var, context));
        vz5Var.setVerticalScrollBarEnabled(false);
        vz5Var.setClipToPadding(false);
        vz5Var.setEnabled(true);
        vz5Var.setSelectorDrawableColor(0);
        uub.l(vz5Var, 21, wtb.A5, null);
        vz5Var.setOnScrollListener(new wz5(zz5Var));
        vz5Var.setOnItemClickListener(new l0(zz5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(vz5Var, sye.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            vz5Var.setSelectorDrawableColor(0);
            vz5Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            o79 o79Var = new o79(context);
            o79Var.setAutoRepeat(true);
            o79Var.f(R.raw.utyan_schedule, es7.E1, es7.E1, null);
            o79Var.d();
            viewGroup.addView(o79Var, sye.t(es7.p2, es7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        zz5Var.m1 = textView;
        op8.v(textView, 1, 20.0f);
        if (i == 2) {
            uub.X(textView, wtb.eh, null);
        } else {
            uub.X(textView, wtb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (oe2.W(M0)) {
                textView.setText(qf6.M0(2131744543, null));
            } else {
                textView.setText(qf6.M0(2131744540, null));
            }
            viewGroup.addView(textView, sye.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(qf6.M0(2131743021, null));
            } else if (oe2.W(M0)) {
                textView.setText(qf6.M0(2131743111, null));
            } else {
                textView.setText(qf6.M0(2131743003, null));
            }
            viewGroup.addView(textView, sye.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(zz5Var.getContext());
        zz5Var.n1 = textView2;
        if (i == 2) {
            uub.X(textView2, wtb.fh, null);
        } else {
            uub.X(textView2, wtb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = zz5Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = u87.C1((TLRPC.Peer) zz5Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = ah7.s1(zz5Var.a).M0(Long.valueOf(-C12));
                if (!oe2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        zz5Var.n1.setMovementMethod(new ll((byte) 0));
        uub.G(zz5Var.n1, wtb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!oe2.T(M0) || M0.megagroup) {
                sb.append(qf6.M0(2131742968, null));
            } else {
                sb.append(qf6.M0(2131743093, null));
            }
            if (zz5Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(qf6.M0(2131743078, null));
            } else {
                zz5Var.l1.setVisibility(8);
            }
            zz5Var.n1.setText(sb);
            zz5Var.n1.setGravity(49);
            viewGroup.addView(zz5Var.n1, sye.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = zz5Var.n1;
            if (z) {
                textView3.setText(qf6.M0(2131742966, null));
            } else {
                textView3.setText(qf6.M0(2131742967, null));
            }
            zz5Var.n1.setGravity((qf6.a0 ? 5 : 3) | 48);
            viewGroup.addView(zz5Var.n1, sye.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(zz5Var.l1, sye.t(zz5Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        fc2 fc2Var = new fc2(zz5Var, context, false);
        zz5Var.k1 = fc2Var;
        ((View) fc2Var.d).setOnClickListener(new sz5(zz5Var, xz5Var, b));
        if (zz5Var.r1 == 0) {
            viewGroup.addView(fc2Var, sye.t(-1, 50, 51, 0, 0, 0, 0));
            fc2 fc2Var2 = new fc2(zz5Var, context, true);
            if (oe2.W(M0)) {
                fc2Var2.a(qf6.M0(2131743097, null), false);
            } else {
                fc2Var2.a(qf6.M0(2131742976, null), false);
            }
            ((View) fc2Var2.d).setOnClickListener(new oe5(zz5Var, (byte) 12));
            viewGroup.addView(fc2Var2, sye.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(fc2Var, sye.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        zz5Var.B0(M0, false);
        if (eVar == null) {
            zz5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(zz5Var);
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
        qd qdVar = new qd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ah7.s1(i2).j1(j);
        qdVar.setOnCancelListener(new rz5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new eu0(qdVar, j, k5Var, gj7Var)), c == true ? 1 : 0));
        try {
            qdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, xz5 xz5Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    A0(context, j, y1, eVar, i, peer, xz5Var);
                    return;
                } else {
                    xz5Var.a(ah7.s1(i3).j1(u87.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            qd qdVar = new qd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ah7.s1(i3).j1(j);
            qdVar.setOnCancelListener(new rz5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new b55(qdVar, k5Var, xz5Var, j, context, eVar, i, peer)), b));
            try {
                qdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        fc2 fc2Var = this.k1;
        if (this.r1 == 0) {
            if (oe2.W(chat)) {
                fc2Var.a(qf6.a0("VoipChannelStartVoiceChat", null, 2131743090, new Object[0]), z);
                return;
            } else {
                fc2Var.a(qf6.a0("VoipGroupStartVoiceChat", null, 2131742959, new Object[0]), z);
                return;
            }
        }
        long C1 = u87.C1(this.s1);
        boolean D = vh3.D(C1);
        int i = this.a;
        if (D) {
            fc2Var.a(qf6.a0("VoipGroupContinueAs", null, 2131743026, mhc.k(ah7.s1(i).X1(Long.valueOf(C1)), true)), z);
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-C1));
            fc2Var.a(qf6.a0("VoipGroupContinueAs", null, 2131743026, M0 != null ? M0.title : ""), z);
        }
    }

    public final void C0() {
        vz5 vz5Var = this.l1;
        if (this.r1 != 0) {
            if (vz5Var.getChildCount() <= 0) {
                int paddingTop = vz5Var.getPaddingTop();
                this.q1 = paddingTop;
                vz5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = vz5Var.getChildAt(0);
            wb9 wb9Var = (wb9) vz5Var.H(childAt);
            int top = childAt.getTop() - pl.M(9.0f);
            if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(pl.M(19.0f) + top);
                this.n1.setTranslationY(pl.M(56.0f) + top);
                this.q1 = i;
                vz5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // ly0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            this.x1.a(inputPeer, this.o1.size() > 1, this.v1, false);
        }
    }

    @Override // ly0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int w0 = wtb.w0(null, wtb.h5, false);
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

    @Override // ly0
    public final boolean z() {
        return false;
    }
}
