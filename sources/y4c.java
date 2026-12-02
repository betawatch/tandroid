// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class y4c extends e implements kr7, yz1, km6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public c42 E0;
    public boolean F;
    public o4c F0;
    public b4c G;
    public FrameLayout G0;
    public boolean H;
    public m91 H0;
    public boolean I;
    public yd2 I0;
    public boolean J;
    public m4c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public ya9 L0;
    public dfc M;
    public yk3 M0;
    public boolean N;
    public yk3 N0;
    public k4c O;
    public boolean O0;
    public d4c P;
    public final on P0;
    public x4c Q;
    public iv8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public d02 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public bl3 V0;
    public boolean W;
    public final boolean W0;
    public float X;
    public ImageView X0;
    public TL_stories.TL_premium_boostsStatus Y;
    public float Y0;
    public long Z;
    public ValueAnimator Z0;
    public final long a;
    public boolean a0;
    public boolean a1;
    public final ArrayList b;
    public final HashSet b0;
    public aoc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public g4c d;
    public NumberTextView d0;
    public v4c d1;
    public idb e;
    public r7 e0;
    public boolean e1;
    public g92 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public xr4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final as3 i1;
    public r7 j0;
    public final g25 j1;
    public a8 k0;
    public final g25 k1;
    public a8 l0;
    public final d25 l1;
    public a8 m0;
    public final wl0 m1;
    public b3c n;
    public r7 n0;
    public smc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public bw8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final p4c r;
    public r7 r0;
    public int r1;
    public final x3c s;
    public u4c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public z4c w;
    public final boolean w0;
    public cj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public y4c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new p4c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new on(new int[]{or7.t5});
        this.T0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.o1 = arrayList;
        RectF rectF = new RectF();
        this.p1 = rectF;
        RectF rectF2 = new RectF();
        this.q1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        this.a = this.arguments.getLong("chat_id", 0L);
        this.u0 = this.arguments.getBoolean("for_select", false);
        this.v0 = this.arguments.getBoolean("forward_to", false);
        this.y0 = this.arguments.getBoolean("bot_share_to", false);
        this.w0 = this.arguments.getBoolean("quote", false);
        this.x0 = this.arguments.getBoolean("reply_to", false);
        this.z0 = this.arguments.getString("voicechat", null);
        this.A0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().h4;
        this.W0 = !rw6.w("topics_end_reached_", r1, getUserConfig().j(), false);
        d25 d25Var = new d25();
        this.l1 = d25Var;
        d25Var.a(getThemedColor(etb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new wl0(d25Var, d25Var, d25Var);
            return;
        }
        this.i1 = new as3(false);
        this.j1 = new g25(null);
        g25 g25Var = new g25(null);
        this.k1 = g25Var;
        wl0 wl0Var = new wl0(g25Var, g25Var, g25Var);
        this.m1 = wl0Var;
        wl0Var.k = true;
    }

    public static e F0(fg7 fg7Var, vi7 vi7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = fg7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new ov1(bundle);
            }
            TLRPC.ChatFull N0 = fg7Var.N0(j);
            if (N0 == null) {
                N0 = vi7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new ov1(bundle);
            }
        }
        return new y4c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(fg7.s1(launchActivity.P), vi7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((y4c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void M0(ov1 ov1Var) {
        if (ov1Var.getParentLayout() == null) {
            return;
        }
        if (ov1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) ov1Var.getParentLayout().getFragmentStack().get(ov1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof y4c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -ov1Var.a());
        ((ActionBarLayout) ov1Var.getParentLayout()).b(ov1Var.getParentLayout().getFragmentStack().size() - 1, new y4c(bundle));
        ov1Var.Ia = true;
        ov1Var.finishFragment();
    }

    @Override // km6
    public final g25 A() {
        return this.k1;
    }

    public final void A0(boolean z) {
        String str;
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            gqc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            et2.u(null, 2131748656, p31.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    public final void B0() {
        x3c x3cVar = this.s;
        fl6 fl6Var = x3cVar.a;
        LongSparseIntArray longSparseIntArray = x3cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (fl6Var.f(j) == null || ((ArrayList) fl6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((q4c) arrayList.get(0)).c != null && ((q4c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        k4c k4cVar = this.O;
        if (k4cVar != null) {
            k4cVar.O0(k4cVar.C1());
        }
        U0(true);
    }

    @Override // yz1
    public final wra C() {
        return this.d;
    }

    public final void C0() {
        yk3 yk3Var = this.N0;
        if (yk3Var != null) {
            int M = gl.M(14.0f);
            bl3 bl3Var = yk3Var.L1;
            float c = (bl3Var != null ? bl3Var.c(M) : 0.0f) + 0.0f;
            bl3 bl3Var2 = this.V0;
            if (bl3Var2 != null) {
                float M2 = gl.M(7.0f);
                bl3 bl3Var3 = this.N0.L1;
                bl3Var2.setTranslationY(c - ((bl3Var3 != null ? bl3Var3.getMetadata().c.a : 0.0f) * M2));
                bl3 bl3Var4 = this.V0;
                int M3 = gl.M(14.0f);
                int M4 = gl.M(7.0f);
                r2 = bl3Var4.c(gl.V1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            bl3 bl3Var5 = this.V0;
            if (bl3Var5 != null) {
                r2 = 0.0f + bl3Var5.c(gl.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? gl.M(51.0f) : 0));
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        gl.W3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            hdVar.U = ue6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            hdVar.U = ue6.M0(2131751454, null);
        }
        alertDialog$Builder.j(ue6.M0(2131751555, null), new nt((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new rmb((byte) 14));
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void I0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof v4c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((v4c) view).O;
        fg7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? bh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            z4c z4cVar = this.w;
            if (z4cVar != null) {
                b5c b5cVar = z4cVar.a;
                Bundle bundle = new Bundle();
                e5c e5cVar = b5cVar.a;
                bundle.putLong("dialog_id", e5cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                sz8 sz8Var = new sz8(bundle, null);
                sz8Var.s = new u1a(b5cVar, tL_forumTopic, (byte) 15);
                e5cVar.presentFragment(sz8Var);
            }
            yk3 yk3Var = this.M0;
            if (yk3Var != null) {
                yk3Var.k3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            R0(view);
            return;
        }
        if (this.inPreviewMode && gl.P1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof yk3) {
                    yk3 yk3Var2 = (yk3) eVar;
                    if (yk3Var2.J3()) {
                        ui7 ui7Var = yk3Var2.r2;
                        if (ui7Var.a == j2 && ui7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.R0 = n;
            Z0(false, false);
        }
        qq4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !gl.P1() && (view instanceof v4c)) {
            v4c v4cVar = (v4c) view;
            if (v4cVar.Z(f)) {
                Q0(v4cVar);
                this.O.M0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        R0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean K0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        fg7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ae2.V(f());
        int i = lz5.p1;
        lz5.z0(parentActivity, this, p31.b0(this), V);
        S0(true);
        return false;
    }

    @Override // yz1
    public final boolean L() {
        return false;
    }

    public final void L0(boolean z) {
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.r3(this.K);
        profileActivity.y3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    @Override // yz1
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? etb.sf : etb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (wja.o() == 0) {
            return;
        }
        g4c g4cVar = this.d;
        if (g4cVar != null) {
            if (z) {
                g4cVar.setLayerType(2, null);
                g4cVar.setClipChildren(false);
                g4cVar.setClipToPadding(false);
            } else {
                g4cVar.setLayerType(0, null);
                g4cVar.setClipChildren(true);
                g4cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (wja.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            k4c k4cVar = this.O;
            if (k4cVar != null) {
                float B = rw6.B(1.0f, this.T0, 0.05f, 1.0f);
                k4cVar.setPivotX(0.0f);
                k4cVar.setPivotY(0.0f);
                k4cVar.setScaleX(B);
                k4cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Q0(tg3 tg3Var) {
        boolean z;
        try {
            tg3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = tg3Var.O;
        rd2 rd2Var = new rd2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new f4c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(rd2Var.f);
        rd2Var.o = true;
        long j = this.a;
        long j2 = -j;
        rd2Var.e(j2, tL_forumTopic.id, null);
        if (ae2.y(15, f())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(ue6.M0(2131751409, null), R.drawable.msg_unpin, null);
            } else {
                a8Var.j(ue6.M0(2131751410, null), R.drawable.msg_pin, null);
            }
            a8Var.setMinimumWidth(or7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: a4c
                public final /* synthetic */ y4c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    y4c y4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            y4c y4cVar2 = this.b;
                            y4cVar2.D0 = true;
                            y4cVar2.O0 = true;
                            y4cVar2.s.t(y4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, y4cVar2);
                            y4cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            y4cVar.O0 = true;
                            y4cVar.s.z(tL_forumTopic2.id, y4cVar.a, !tL_forumTopic2.closed);
                            y4cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            y4cVar.E0(hashSet, new oq4(y4cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().p2(j2, tL_forumTopic.id, null)) {
            a8Var2.j(ue6.M0(2131743491, null), R.drawable.msg_mute, null);
        } else {
            a8Var2.j(ue6.M0(2131748057, null), R.drawable.msg_unmute, null);
        }
        a8Var2.setMinimumWidth(or7.p2);
        a8Var2.setOnClickListener(new hf((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (ae2.i(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(ue6.M0(2131745798, null), R.drawable.msg_topic_restart, null);
            } else {
                a8Var3.j(ue6.M0(2131751996, null), R.drawable.msg_topic_close, null);
            }
            a8Var3.setMinimumWidth(or7.p2);
            final byte b2 = 1;
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: a4c
                public final /* synthetic */ y4c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    y4c y4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            y4c y4cVar2 = this.b;
                            y4cVar2.D0 = true;
                            y4cVar2.O0 = true;
                            y4cVar2.s.t(y4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, y4cVar2);
                            y4cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            y4cVar.O0 = true;
                            y4cVar.s.z(tL_forumTopic2.id, y4cVar.a, !tL_forumTopic2.closed);
                            y4cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            y4cVar.E0(hashSet, new oq4(y4cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (ae2.e(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(ue6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            a8Var4.c(etb.q7, etb.p7);
            a8Var4.setMinimumWidth(or7.p2);
            final byte b3 = 2;
            a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: a4c
                public final /* synthetic */ y4c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    y4c y4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            y4c y4cVar2 = this.b;
                            y4cVar2.D0 = true;
                            y4cVar2.O0 = true;
                            y4cVar2.s.t(y4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, y4cVar2);
                            y4cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            y4cVar.O0 = true;
                            y4cVar.s.z(tL_forumTopic2.id, y4cVar.a, !tL_forumTopic2.closed);
                            y4cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            y4cVar.E0(hashSet, new oq4(y4cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / or7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, vxe.c(-1.0f, -1));
        }
        ov1 ov1Var = new ov1(rw6.k(j, "chat_id"));
        qq4.a(ov1Var, ui7.a(j2, B2 ? bh3.n(tg3Var.O.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(ov1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(View view) {
        v4c v4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        x3c x3cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof v4c) || (tL_forumTopic = (v4cVar = (v4c) view).O) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        v4cVar.d0(hashSet.contains(Integer.valueOf(i2)), true);
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.f(null)) {
            r6 t = this.actionBar.t(null);
            if (this.inPreviewMode) {
                t.setBackgroundColor(0);
                t.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(t.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(gl.o());
            this.d0.setTextColor(getThemedColor(etb.y8));
            t.addView(this.d0, vxe.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new awb((byte) 1));
            this.e0 = t.g(4, R.drawable.msg_pin, gl.M(54.0f));
            this.f0 = t.g(5, R.drawable.msg_unpin, gl.M(54.0f));
            this.g0 = t.g(6, R.drawable.msg_mute, gl.M(54.0f));
            this.h0 = t.h(7, R.drawable.msg_delete, gl.M(54.0f), ue6.M0(2131751555, null));
            r7 h = t.h(12, R.drawable.msg_archive_hide, gl.M(54.0f), ue6.M0(2131749071, null));
            this.i0 = h;
            h.setVisibility(8);
            r7 h2 = t.h(13, R.drawable.msg_archive_show, gl.M(54.0f), ue6.M0(2131745068, null));
            this.j0 = h2;
            h2.setVisibility(8);
            r7 h3 = t.h(0, R.drawable.ic_ab_other, gl.M(54.0f), ue6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, ue6.M0(2131748424, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, ue6.M0(2131751996, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, ue6.M0(2131745798, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        or7.e().k(or7.u4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            x3cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = x3cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (ae2.y(15, M0) && !f.hidden) {
                    if (f.pinned) {
                        i5++;
                    } else {
                        z2 = (z4 ? 1 : 0) + 1;
                        Iterator it2 = it;
                        if (!getMessagesController().p2(-j, intValue, null)) {
                            i4++;
                        }
                        z3 = z2;
                        it = it2;
                    }
                }
            }
            z2 = z4 ? 1 : 0;
            Iterator it22 = it;
            if (!getMessagesController().p2(-j, intValue, null)) {
            }
            z3 = z2;
            it = it22;
        }
        boolean z5 = z3;
        a8 a8Var = this.k0;
        if (i3 > 0) {
            a8Var.setVisibility(0);
            str = null;
            this.k0.j(ue6.M0(2131748424, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            a8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(ue6.M0(2131752122, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(ue6.M0(2131752132, str));
        }
        this.e0.setVisibility((z5 == z && i5 == 0) ? 0 : i);
        this.f0.setVisibility((i5 != z || z5) ? i : 0);
        this.d0.a(hashSet.size(), z);
        Iterator it3 = hashSet.iterator();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (it3.hasNext()) {
            HashSet hashSet2 = hashSet;
            TLRPC.TL_forumTopic f2 = x3cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (ae2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (ae2.i(this.currentAccount, M0, f2)) {
                    if (f2.id == 1) {
                        if (f2.hidden) {
                            i10++;
                        } else {
                            i9++;
                        }
                    }
                    if (!f2.hidden) {
                        if (f2.closed) {
                            i6++;
                        } else {
                            i7++;
                        }
                    }
                }
            }
            hashSet = hashSet2;
        }
        HashSet hashSet3 = hashSet;
        this.l0.setVisibility((i6 != 0 || i7 <= 0) ? 8 : 0);
        this.l0.setText(ue6.M0(i7 > 1 ? 2131751995 : 2131751996, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? ue6.M0(2131745797, null) : ue6.M0(2131745798, null));
        this.h0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.i0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.j0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.n0.m();
        V0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0211, code lost:
    
        if (getMessagesController().n.contains(java.lang.Long.valueOf(r1.id)) != false) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ec  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, v46] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(boolean z) {
        ?? r12;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.ChatFull chatFull;
        String str;
        String M0;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatParticipants chatParticipants;
        if (this.fragmentView == null || this.f == null) {
            return;
        }
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (rgc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (ae2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean w = rw6.w("dialog_bar_report", j2, sharedPreferences, false);
        boolean w2 = rw6.w("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(ue6.M0(2131745966, null));
            } else if (this.w0) {
                this.f.setTitle(ue6.M0(2131746143, null));
            } else if (this.y0) {
                this.f.setTitle(ue6.M0(2131752950, null));
            } else {
                g92 g92Var = this.f;
                if (this.v0) {
                    g92Var.setTitle(ue6.M0(2131750527, null));
                } else {
                    g92Var.setTitle(ue6.M0(2131745364, null));
                }
            }
            this.q0.setVisibility(8);
            g92 g92Var2 = this.f;
            if (g92Var2 != null && g92Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = gl.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
            }
            this.f.n(false);
            this.f.getSubtitleTextView().setVisibility(8);
        } else {
            if (M02 != null) {
                this.f.setTitle(M02.title);
                str = null;
                this.f.j(null, getMessagesController().p2(j2, 0L, null) ? getThemedDrawable("drawableMuteIcon") : null);
            } else {
                str = null;
            }
            TLRPC.ChatFull N0 = getMessagesController().N0(j);
            if (N0 != null && (chatFull2 = this.K) != null && (chatParticipants = chatFull2.participants) != null) {
                N0.participants = chatParticipants;
            }
            this.K = N0;
            if (N0 != null) {
                int i = N0.participants_count;
                if (i <= 0) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(j));
                    M0 = M04 == null ? ue6.M0(2131748522, str) : ae2.t0(M04) ? ue6.M0(2131748381, str).toLowerCase() : ue6.M0(2131748384, str).toLowerCase();
                } else {
                    M0 = ue6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = ue6.M0(2131748522, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = fg7.s1(this.currentAccount).X3.getLong(rw6.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !ae2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!ae2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    dfc dfcVar = this.M;
                    if (z8) {
                        dfcVar.setText(ue6.M0(2131752359, r12));
                    } else {
                        dfcVar.setText(ue6.M0(2131752361, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                gl.U3(this.o0, z4, 0.5f, z3, z7);
                gl.U3(this.M, z4 ^ z3, 0.5f, z3, z7);
                N0(0);
            }
            if (!z5 || (!w2 && !w)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    bw8 bw8Var = this.p0;
                    if (z7) {
                        bw8Var.animate().translationY(z2 ? 0.0f : gl.M(53.0f)).setListener(new i4c(this, z2, (byte) 1));
                    } else {
                        bw8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : gl.M(53.0f));
                    }
                }
                C0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!ae2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((ae2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ae2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || ae2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || ae2.N(M02)) ? 8 : 0);
                U0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                A0(false);
            }
            this.M.setText(ue6.M0(2131745917, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            gl.U3(this.o0, false, 0.5f, true, false);
            gl.U3(this.M, true, 0.5f, true, false);
            N0(1);
        } else {
            this.M.a(ue6.M0(2131752357, r12), z7);
            this.M.setEnabled(false);
            gl.U3(this.o0, false, 0.5f, true, z7);
            gl.U3(this.M, true, 0.5f, true, z7);
            N0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        C0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!ae2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((ae2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ae2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || ae2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || ae2.N(M02)) ? 8 : 0);
        U0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        A0(false);
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(etb.sf));
        this.h.updateColors();
        bw8 bw8Var = this.p0;
        int i = etb.d6;
        bw8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(etb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        if (this.R == null) {
            return;
        }
        fg7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (ae2.r0(getMessagesController().M0(Long.valueOf(j))) || !ae2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z = ae2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            p4c p4cVar = this.r;
            p4cVar.l(0, p4cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        aoc aocVar = this.b1;
        if (aocVar != null) {
            aocVar.setTranslationY((-gl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-gl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = nf4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, km6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(etb.v8);
        a aVar = this.actionBar;
        int i = etb.y8;
        aVar.L(yn2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(yn2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(yn2.f(this.X, getThemedColor(etb.t8), getThemedColor(etb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(yn2.f(this.X, getThemedColor(etb.s8), getThemedColor(etb.d6)));
    }

    public final void Y0() {
        c42 c42Var = this.E0;
        if (c42Var == null || c42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        zn2 zn2Var = new zn2(R.drawable.ic_ab_other, 0);
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        if (ae2.y(15, f())) {
            this.E0.e.setText(gl.H2(gl.T2(ue6.M0(2131747854, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = ue6.M0(2131750427, null);
        TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(gl.T2(ue6.a0("NoTopicsDescriptionUser", null, 2131747853, M0)));
    }

    public final void Z0(boolean z, boolean z2) {
        b4c b4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        x3c x3cVar = this.s;
        long j = this.a;
        ArrayList l = x3cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (rgc.w(fg7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new q4c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new q4c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !x3cVar.e(j) && this.W0) {
                arrayList.add(new q4c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                q4c q4cVar = (q4c) arrayList.get(i2);
                if (q4cVar != null && (tL_forumTopic = q4cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            k4c k4cVar = this.O;
            if (k4cVar != null) {
                if (k4cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            p4c p4cVar = this.r;
            if (p4cVar != null) {
                p4cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (b4cVar = this.G) != null) {
                b4cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override // yz1
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // yz1
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        wn5 wn5Var;
        wn5 wn5Var2;
        yk3 yk3Var = this.N0;
        final byte b = 0;
        this.f1 = (yk3Var == null || !yk3Var.X) ? 0 : gl.M(72.0f);
        yk3 yk3Var2 = this.N0;
        this.g1 = (yk3Var2 == null || !yk3Var2.X) ? 0 : gl.M(64.0f);
        g4c g4cVar = new g4c(this, context);
        this.d = g4cVar;
        this.fragmentView = g4cVar;
        cub.h(etb.d6, getResourceProvider(), g4cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!gl.P1() || ((wn5Var2 = this.parentLayout) != null && ((ActionBarLayout) wn5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new j4c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: y3c
            public final /* synthetic */ y4c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var;
                byte b3 = b;
                y4c y4cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!y4cVar.t0) {
                            y4cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        y4cVar.getMessagesController().f2(-y4cVar.a, null, y4cVar.f());
                        y4cVar.S0(false);
                        break;
                    case 2:
                        y4cVar.finishPreviewFragment();
                        break;
                    case 3:
                        yk3 yk3Var3 = y4cVar.N0;
                        if (yk3Var3 != null && (r7Var = yk3Var3.k0) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                    default:
                        y4cVar.presentFragment(d3c.f0(y4cVar.a, 0L));
                        break;
                }
            }
        });
        r6 x = this.actionBar.x();
        byte b3 = 24;
        final byte b4 = 3;
        if (this.N0 != null) {
            r7 a = x.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: y3c
                public final /* synthetic */ y4c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b32 = b4;
                    y4c y4cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!y4cVar.t0) {
                                y4cVar.L0(false);
                                break;
                            }
                            break;
                        case 1:
                            y4cVar.getMessagesController().f2(-y4cVar.a, null, y4cVar.f());
                            y4cVar.S0(false);
                            break;
                        case 2:
                            y4cVar.finishPreviewFragment();
                            break;
                        case 3:
                            yk3 yk3Var3 = y4cVar.N0;
                            if (yk3Var3 != null && (r7Var = yk3Var3.k0) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                        default:
                            y4cVar.presentFragment(d3c.f0(y4cVar.a, 0L));
                            break;
                    }
                }
            });
        } else {
            r7 a2 = x.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new b20(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(ue6.M0(2131745551, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            cub.X(searchField, etb.G6, getResourceProvider());
            cub.D(searchField, etb.Jj, getResourceProvider());
            cub.v(searchField, etb.Ne, getResourceProvider());
        }
        r7 b5 = x.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b5;
        b5.setContentDescription(ue6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, ue6.M0(2131743646, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, ue6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new t69(R.raw.boosts, gl.M(24.0f), gl.M(24.0f)), ue6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, ue6.M0(2131751659, null));
        this.V = this.r0.e(15, R.drawable.msg_report, ue6.M0(2131745944, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, ue6.M0(2131748733, null), true, false, null);
        g92 g92Var = new g92(context, this, false, this.resourceProvider);
        this.f = g92Var;
        g92Var.getAvatarImageView().setRoundRadius(gl.M(16.0f));
        this.f.setOccupyStatusBar((!gl.P1() || ((wn5Var = this.parentLayout) != null && ((ActionBarLayout) wn5Var).b)) && !this.inPreviewMode);
        g92 g92Var2 = this.f;
        long j = -this.a;
        g92Var2.b = j < 0;
        g92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, vxe.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, b7));
        }
        this.O = new k4c(this, context);
        eoc eocVar = new eoc(this.d);
        ViewGroup viewGroup = this.d;
        wl0 wl0Var = this.m1;
        wl0Var.h = eocVar;
        wl0Var.i = viewGroup;
        k4c k4cVar = this.O;
        yk3 yk3Var3 = this.N0;
        if (yk3Var3 != null) {
            viewGroup = (ViewGroup) yk3Var3.getFragmentView();
        }
        k4c k4cVar2 = this.O;
        Objects.requireNonNull(k4cVar2);
        this.n1 = new smc(k4cVar, viewGroup, new hf5(k4cVar2, (byte) 2));
        this.O.H0(new oq4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        pq4 d = qq4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        cj3 cj3Var = new cj3(this, gl.H2(ue6.M0(2131754714, null), spannableString, "#"), gl.H2(ue6.M0(2131754716, null), spannableString, "#"));
        this.x = cj3Var;
        cj3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        m4c m4cVar = new m4c(this);
        this.O.setHideIfEmpty(false);
        m4cVar.m = false;
        m4cVar.C = false;
        k4c k4cVar3 = this.O;
        this.J0 = m4cVar;
        k4cVar3.setItemAnimator(m4cVar);
        this.O.setOnScrollListener(new n4c(this, b));
        k4c k4cVar4 = this.O;
        k4cVar4.X1 = true;
        k4cVar4.Y1 = false;
        ya9 ya9Var = new ya9(k4cVar4, true);
        this.L0 = ya9Var;
        this.O.setItemsEnterAnimator(ya9Var);
        this.O.setOnItemClickListener(new l89(this, b3));
        this.O.setOnItemLongClickListener(new z3c(this));
        this.O.setOnScrollListener(new n4c(this, b2));
        k4c k4cVar5 = this.O;
        b4c b4cVar = new b4c(this);
        this.G = b4cVar;
        k4cVar5.setLayoutManager(b4cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new c4c(this));
        x4c x4cVar = new x4c(this);
        this.Q = x4cVar;
        d4c d4cVar = new d4c(this, x4cVar);
        this.P = d4cVar;
        d4cVar.h(this.O);
        this.d.addView(this.O, vxe.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -gl.M(100.0f);
        xr4 xr4Var = new xr4(this.resourceProvider, getParentActivity(), false);
        this.h = xr4Var;
        this.d.addView(xr4Var, xr4.b());
        final byte b9 = 4;
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: y3c
            public final /* synthetic */ y4c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b9;
                y4c y4cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!y4cVar.t0) {
                            y4cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        y4cVar.getMessagesController().f2(-y4cVar.a, null, y4cVar.f());
                        y4cVar.S0(false);
                        break;
                    case 2:
                        y4cVar.finishPreviewFragment();
                        break;
                    case 3:
                        yk3 yk3Var32 = y4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        y4cVar.presentFragment(d3c.f0(y4cVar.a, 0L));
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.h.setContentDescription(ue6.M0(2131751659, null));
        rm4 rm4Var = new rm4(context, null);
        rm4Var.setViewType(24);
        rm4Var.setVisibility(8);
        rm4Var.x = true;
        b3c b3cVar = new b3c(context, b2);
        TextView textView = new TextView(context);
        b3cVar.d = textView;
        if (ue6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new zn2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131743899, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131743899, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new zn2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        cub.X(textView, etb.y6, getResourceProvider());
        boolean z = ue6.a0;
        b3cVar.addView(textView, vxe.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = b3cVar;
        textView.setAlpha(0.0f);
        c42 c42Var = new c42(this, context, rm4Var);
        this.E0 = c42Var;
        try {
            c42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(ue6.M0(2131747856, null));
        Y0();
        this.n.addView(rm4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new bw8(context, (byte) 18);
        dfc dfcVar = new dfc(context);
        this.M = dfcVar;
        this.p0.addView(dfcVar);
        this.d.addView(this.p0, vxe.e(-1, 51, 80));
        this.M.setOnClickListener(new e4c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(gl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, vxe.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(ue6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i = etb.Ue;
        imageView2.setBackground(wsb.c(null, wsb.b(getThemedColor(i))));
        cub.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, vxe.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: y3c
            public final /* synthetic */ y4c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b2;
                y4c y4cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!y4cVar.t0) {
                            y4cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        y4cVar.getMessagesController().f2(-y4cVar.a, null, y4cVar.f());
                        y4cVar.S0(false);
                        break;
                    case 2:
                        y4cVar.finishPreviewFragment();
                        break;
                    case 3:
                        yk3 yk3Var32 = y4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        y4cVar.presentFragment(d3c.f0(y4cVar.a, 0L));
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        idb idbVar = new idb((byte) 4, context, this);
        this.e = idbVar;
        if (this.N0 == null) {
            this.d.addView(idbVar, vxe.e(-1, -1, or7.D1));
        }
        u4c u4cVar = new u4c(this, context);
        this.s0 = u4cVar;
        u4cVar.setVisibility(8);
        this.e.addView(this.s0, vxe.d(-1, -1.0f, or7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        u4c u4cVar2 = this.s0;
        int i2 = etb.d6;
        cub.h(i2, getResourceProvider(), u4cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        bl3 bl3Var = new bl3(context);
        this.V0 = bl3Var;
        bl3Var.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
        ul0 c = wl0Var.c(this.V0, izd.n(this.resourceProvider), false);
        zo8.r(c, gl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new oq4(this, b2));
        this.d.addView(this.V0, vxe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f = f();
        if (f != null) {
            d02 d02Var = new d02(this, f);
            this.S0 = d02Var;
            this.V0.addView(d02Var.b(), vxe.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            d02 d02Var2 = this.S0;
            d02Var2.m = new z3c(this);
            TLRPC.ChatFull chatFull = this.K;
            d02Var2.j = chatFull;
            if (chatFull != null) {
                d02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            m91 m91Var = new m91(this, context, this);
            this.H0 = m91Var;
            this.G0.addView(m91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = vxe.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = gl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        iv8 iv8Var = new iv8((byte) 15, context, this);
        this.Q0 = iv8Var;
        iv8Var.setForeground(new ColorDrawable(yn2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: y3c
            public final /* synthetic */ y4c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b6;
                y4c y4cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!y4cVar.t0) {
                            y4cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        y4cVar.getMessagesController().f2(-y4cVar.a, null, y4cVar.f());
                        y4cVar.S0(false);
                        break;
                    case 2:
                        y4cVar.finishPreviewFragment();
                        break;
                    case 3:
                        yk3 yk3Var32 = y4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        y4cVar.presentFragment(d3c.f0(y4cVar.a, 0L));
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && gl.P1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof yk3) {
                    yk3 yk3Var4 = (yk3) eVar;
                    if (yk3Var4.J3()) {
                        ui7 ui7Var = yk3Var4.r2;
                        if (ui7Var.a == j) {
                            this.R0 = ui7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Z0(false, false);
        }
        S0(false);
        T0();
        if (ae2.R(f())) {
            getMessagesController().G0().a(j, new lm9(this, (byte) 22));
        }
        View view = this.fragmentView;
        z3c z3cVar = new z3c(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(view, z3cVar);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = or7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                d02 d02Var = this.S0;
                if (d02Var != null) {
                    d02Var.j = chatFull2;
                    d02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == or7.y5) {
            S0(false);
        } else if (i == or7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == or7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = fg7.s5;
            if (intValue == 8192) {
                S0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().h4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Z0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == or7.r) {
            Z0(false, false);
        } else if (i == or7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                m91 m91Var = this.H0;
                if (m91Var != null) {
                    m91Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == or7.f0) {
            Z0(false, false);
            S0(true);
        } else if (i != or7.u5 && i == or7.s) {
            removeSelfFromStack(true);
        }
        if (i == or7.h0 && getParentActivity() != null && this.inPreviewMode && gl.P1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.R0 != 0) {
                    this.R0 = 0L;
                    Z0(false, false);
                    return;
                }
                return;
            }
            if (this.R0 != longValue2) {
                this.R0 = longValue2;
                Z0(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // yz1
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // yz1
    public final yd2 getGroupCall() {
        yd2 yd2Var = this.I0;
        if (yd2Var == null || !(yd2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return yd2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        u4c u4cVar = this.s0;
        if (u4cVar != null && u4cVar.a0 != null) {
            int i = m85.h;
        }
        return arrayList;
    }

    @Override // yz1
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? etb.d6 : etb.s8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(etb.w8);
        }
        return yn2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // km6
    public final g25 j() {
        return this.j1;
    }

    @Override // yz1
    public final boolean n() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b0.isEmpty()) {
            if (!this.t0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.G(this.q0.T(false));
            }
        } else if (z) {
            D0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        fg7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().B4(j2);
        or7.f(this.currentAccount).b(this, or7.y5);
        or7.f(this.currentAccount).b(this, or7.q3);
        or7.f(this.currentAccount).b(this, or7.T);
        or7.f(this.currentAccount).b(this, or7.t5);
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.r);
        or7.f(this.currentAccount).b(this, or7.v2);
        or7.f(this.currentAccount).b(this, or7.f0);
        or7.f(this.currentAccount).b(this, or7.u5);
        or7.f(this.currentAccount).b(this, or7.s);
        or7.f(this.currentAccount).b(this, or7.h0);
        Z0(false, false);
        i6a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ae2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TL_account.getNotifyExceptions getnotifyexceptions = new TL_account.getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            getnotifyexceptions.peer = tL_inputNotifyPeer;
            getnotifyexceptions.flags |= 1;
            tL_inputNotifyPeer.peer = getMessagesController().j1(j2);
            getConnectionsManager().sendRequest(getnotifyexceptions, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P0.e();
        or7.f(this.currentAccount).n(this, or7.y5);
        or7.f(this.currentAccount).n(this, or7.q3);
        or7.f(this.currentAccount).n(this, or7.T);
        or7.f(this.currentAccount).n(this, or7.t5);
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.r);
        or7.f(this.currentAccount).n(this, or7.v2);
        or7.f(this.currentAccount).n(this, or7.f0);
        or7.f(this.currentAccount).n(this, or7.u5);
        or7.f(this.currentAccount).n(this, or7.s);
        or7.f(this.currentAccount).n(this, or7.h0);
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ae2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().l4(-j);
        }
        yk3 yk3Var = this.N0;
        if (yk3Var == null || yk3Var.H3 == null) {
            return;
        }
        yk3Var.getActionBar().setSearchAvatarImageView(null);
        this.N0.H3.N = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().h4.r;
        long j = this.a;
        int i = longSparseIntArray.get(j, 0) - 1;
        longSparseIntArray.put(j, i >= 0 ? i : 0);
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        x3c x3cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = x3cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        x3cVar.y(j, true);
        this.H = false;
        gl.W3(this.O);
        this.H = true;
        setBulletinDelegate(new fy(this, (byte) 22));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (wja.o() == 0 || !this.U0) {
            return;
        }
        P0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        d25 d25Var = this.l1;
        if (d25Var != null) {
            d25Var.a(getThemedColor(etb.d6));
        }
        if (this.X0 != null && (b = wsb.b(getThemedColor(etb.Ue))) != this.r1) {
            this.r1 = b;
            etb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(etb.G8), true);
            this.actionBar.N(getThemedColor(etb.E8), false, true);
            this.actionBar.N(getThemedColor(etb.F8), true, true);
            this.actionBar.O(getThemedColor(etb.I5), true);
        }
        iv8 iv8Var = this.Q0;
        if (iv8Var != null && (iv8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(yn2.o(getThemedColor(etb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(etb.d6));
            }
            cj3 cj3Var = this.x;
            if (cj3Var != null) {
                cj3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(etb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(etb.Ne));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        qj3 qj3Var;
        iv8 iv8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (iv8Var = this.Q0) != null) {
            if (iv8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            A0(false);
        }
        this.P0.e();
        if (z) {
            return;
        }
        if (this.u0 && this.I) {
            removeSelfFromStack();
            yk3 yk3Var = this.M0;
            if (yk3Var != null) {
                yk3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            yk3 yk3Var2 = this.N0;
            if (yk3Var2 == null || (qj3Var = yk3Var2.H3) == null || !qj3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        iv8 iv8Var = this.Q0;
        if (iv8Var == null || iv8Var.getVisibility() != 0) {
            return;
        }
        iv8 iv8Var2 = this.Q0;
        if (z) {
            iv8Var2.setAlpha(1.0f - f);
        } else {
            iv8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override // yz1
    public final g92 p() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            O0(true);
        } else {
            this.U0 = false;
            O0(false);
            P0(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        g92 g92Var = this.f;
        if (g92Var != null) {
            g92Var.setAlpha(f);
            this.r0.setAlpha(f);
            r7 r7Var = this.q0;
            if (r7Var != null) {
                r7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        g92 g92Var = this.f;
        if (g92Var != null) {
            g92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * gl.M(40.0f));
        }
    }

    @Override // km6
    public final void u() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        qj3 qj3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            aoc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                cub.h(etb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, vxe.c(44.0f, -1));
        }
        byte b2 = 2;
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        gl.U3(this.s0, false, 1.0f, true, true);
        yk3 yk3Var = this.N0;
        if (yk3Var != null && (qj3Var = yk3Var.H3) != null) {
            qj3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new a2c(this, b2));
        this.s0.setVisibility(0);
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            U0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new i4c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(q53.f);
        this.Z0.start();
        or7.e().k(or7.u4, Boolean.TRUE);
    }

    public final void y0() {
        as3 as3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.i1) == null) {
            return;
        }
        int M = gl.M(48.0f);
        int M2 = gl.M(48.0f) + ((int) this.V0.c(gl.M(14.0f)));
        yk3 yk3Var = this.N0;
        if (yk3Var != null) {
            view = yk3Var.fragmentView;
            aVar = yk3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - gl.M(8.0f);
        int M3 = measuredHeight - gl.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, mb6.e(262144) ? 0.0f : -gl.M(48.0f));
        as3Var.g(this.N0 != null ? 2 : 1, this.o1);
        as3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void z0() {
        b4c b4cVar;
        x3c x3cVar = this.s;
        long j = this.a;
        if (x3cVar.e(j) || (b4cVar = this.G) == null) {
            return;
        }
        int M0 = b4cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            x3cVar.o(j);
        }
        B0();
    }

    @Override // km6
    public final void G() {
    }

    @Override // yz1
    public final void r() {
    }

    @Override // yz1
    public final void K(int i, int i2, int i3, int i4, boolean z, boolean z2) {
    }
}
