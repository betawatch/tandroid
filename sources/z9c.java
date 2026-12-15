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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class z9c extends e implements nv7, r02, xp6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public u42 E0;
    public boolean F;
    public q9c F0;
    public d9c G;
    public FrameLayout G0;
    public boolean H;
    public ma1 H0;
    public boolean I;
    public ze2 I0;
    public boolean J;
    public o9c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public hf9 L0;
    public ekc M;
    public om3 M0;
    public boolean N;
    public om3 N0;
    public m9c O;
    public boolean O0;
    public f9c P;
    public final qo P0;
    public y9c Q;
    public pz8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public w02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public rm3 V0;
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
    public ctc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public i9c d;
    public NumberTextView d0;
    public w9c d1;
    public iib e;
    public t7 e0;
    public boolean e1;
    public aa2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public vt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final st3 i1;
    public t7 j0;
    public final m55 j1;
    public c8 k0;
    public final m55 k1;
    public c8 l0;
    public final i55 l1;
    public c8 m0;
    public final tm0 m1;
    public d8c n;
    public t7 n0;
    public urc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public j09 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final r9c r;
    public t7 r0;
    public int r1;
    public final z8c s;
    public v9c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public aac w;
    public final boolean w0;
    public sk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public z9c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new r9c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new qo(new int[]{rv7.v5});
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
        this.s = getMessagesController().j4;
        this.W0 = !d37.v("topics_end_reached_", r1, getUserConfig().j(), false);
        i55 i55Var = new i55();
        this.l1 = i55Var;
        i55Var.a(getThemedColor(cyb.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new tm0(i55Var, i55Var, i55Var);
            return;
        }
        this.i1 = new st3(false);
        this.j1 = new m55(null);
        m55 m55Var = new m55(null);
        this.k1 = m55Var;
        tm0 tm0Var = new tm0(m55Var, m55Var, m55Var);
        this.m1 = tm0Var;
        tm0Var.k = true;
    }

    public static e G0(lj7 lj7Var, zl7 zl7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = lj7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new gw1(bundle);
            }
            TLRPC.ChatFull N0 = lj7Var.N0(j);
            if (N0 == null) {
                N0 = zl7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new gw1(bundle);
            }
        }
        return new z9c(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(lj7.s1(launchActivity.P), zl7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((z9c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N0(gw1 gw1Var) {
        if (gw1Var.getParentLayout() == null) {
            return;
        }
        if (gw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) gw1Var.getParentLayout().getFragmentStack().get(gw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof z9c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -gw1Var.a());
        ((ActionBarLayout) gw1Var.getParentLayout()).b(gw1Var.getParentLayout().getFragmentStack().size() - 1, new z9c(bundle));
        gw1Var.La = true;
        gw1Var.finishFragment();
    }

    public final void A0() {
        d9c d9cVar;
        z8c z8cVar = this.s;
        long j = this.a;
        if (z8cVar.e(j) || (d9cVar = this.G) == null) {
            return;
        }
        int M0 = d9cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            z8cVar.o(j);
        }
        C0();
    }

    @Override // xp6
    public final m55 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            hvc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            zu2.u(null, 2131748631, m41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        z8c z8cVar = this.s;
        to6 to6Var = z8cVar.a;
        LongSparseIntArray longSparseIntArray = z8cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (to6Var.f(j) == null || ((ArrayList) to6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((s9c) arrayList.get(0)).c != null && ((s9c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        m9c m9cVar = this.O;
        if (m9cVar != null) {
            m9cVar.Q0(m9cVar.D1());
        }
        V0(true);
    }

    @Override // r02
    public final mwa D() {
        return this.d;
    }

    public final void D0() {
        om3 om3Var = this.N0;
        if (om3Var != null) {
            int M = bm.M(14.0f);
            rm3 rm3Var = om3Var.L1;
            float c = (rm3Var != null ? rm3Var.c(M) : 0.0f) + 0.0f;
            rm3 rm3Var2 = this.V0;
            if (rm3Var2 != null) {
                float M2 = bm.M(7.0f);
                rm3 rm3Var3 = this.N0.L1;
                rm3Var2.setTranslationY(c - ((rm3Var3 != null ? rm3Var3.getMetadata().c.a : 0.0f) * M2));
                rm3 rm3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                r2 = rm3Var4.c(bm.X1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            rm3 rm3Var5 = this.V0;
            if (rm3Var5 != null) {
                r2 = 0.0f + rm3Var5.c(bm.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? bm.M(51.0f) : 0));
    }

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Y3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = hi6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = hi6.M0(2131751456, null);
        }
        alertDialog$Builder.j(hi6.M0(2131751557, null), new mu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 23));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void J0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v() || !(view instanceof w9c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((w9c) view).N;
        lj7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            aac aacVar = this.w;
            if (aacVar != null) {
                cac cacVar = aacVar.a;
                Bundle bundle = new Bundle();
                fac facVar = cacVar.a;
                bundle.putLong("dialog_id", facVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                e49 e49Var = new e49(bundle, null);
                e49Var.s = new x0a(cacVar, tL_forumTopic, (byte) 18);
                facVar.presentFragment(e49Var);
            }
            om3 om3Var = this.M0;
            if (om3Var != null) {
                om3Var.k3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            S0(view);
            return;
        }
        if (this.inPreviewMode && bm.R1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof om3) {
                    om3 om3Var2 = (om3) eVar;
                    if (om3Var2.K3()) {
                        yl7 yl7Var = om3Var2.r2;
                        if (yl7Var.a == j2 && yl7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.R0 = n;
            a1(false, false);
        }
        os4.m(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.R1() && (view instanceof w9c)) {
            w9c w9cVar = (w9c) view;
            if (w9cVar.Z(f)) {
                R0(w9cVar);
                this.O.O0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        S0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // r02
    public final boolean L() {
        return false;
    }

    public final boolean L0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        lj7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = bf2.V(f());
        int i = v26.p1;
        v26.z0(parentActivity, this, m41.b0(this), V);
        T0(true);
        return false;
    }

    public final void M0(boolean z) {
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.C3(this.K);
        profileActivity.J3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    @Override // r02
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? cyb.mf : cyb.k7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            T0(false);
        }
    }

    public final void P0(boolean z) {
        if (goa.o() == 0) {
            return;
        }
        i9c i9cVar = this.d;
        if (i9cVar != null) {
            if (z) {
                i9cVar.setLayerType(2, null);
                i9cVar.setClipChildren(false);
                i9cVar.setClipToPadding(false);
            } else {
                i9cVar.setLayerType(0, null);
                i9cVar.setClipChildren(true);
                i9cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (goa.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            m9c m9cVar = this.O;
            if (m9cVar != null) {
                float z = d37.z(1.0f, this.T0, 0.05f, 1.0f);
                m9cVar.setPivotX(0.0f);
                m9cVar.setPivotY(0.0f);
                m9cVar.setScaleX(z);
                m9cVar.setScaleY(z);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(z);
                this.actionBar.setScaleY(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void R0(ki3 ki3Var) {
        boolean z;
        try {
            ki3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ki3Var.N;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new h9c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(se2Var.f);
        se2Var.o = true;
        long j = this.a;
        long j2 = -j;
        se2Var.e(j2, tL_forumTopic.id, null);
        if (bf2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(hi6.M0(2131751411, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(hi6.M0(2131751412, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(rv7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: c9c
                public final /* synthetic */ z9c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().p2(j2, tL_forumTopic.id, null)) {
            c8Var2.k(hi6.M0(2131743407, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(hi6.M0(2131748025, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(rv7.p2);
        c8Var2.setOnClickListener(new dg((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (bf2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(hi6.M0(2131745723, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(hi6.M0(2131751998, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(rv7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: c9c
                public final /* synthetic */ z9c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (bf2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(hi6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(cyb.k7, cyb.j7);
            c8Var4.setMinimumWidth(rv7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: c9c
                public final /* synthetic */ z9c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / rv7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, h3f.c(-1.0f, -1));
        }
        gw1 gw1Var = new gw1(d37.k(j, "chat_id"));
        os4.a(gw1Var, yl7.a(j2, B2 ? si3.n(ki3Var.N.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(gw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(View view) {
        w9c w9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z8c z8cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof w9c) || (tL_forumTopic = (w9cVar = (w9c) view).N) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        w9cVar.c0(hashSet.contains(Integer.valueOf(i2)), true);
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.d(null)) {
            s6 t = this.actionBar.t(null);
            if (this.inPreviewMode) {
                t.setBackgroundColor(0);
                t.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(t.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(bm.o());
            this.d0.setTextColor(getThemedColor(cyb.s8));
            t.addView(this.d0, h3f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new y52((byte) 27));
            this.e0 = t.f(4, R.drawable.msg_pin, bm.M(54.0f));
            this.f0 = t.f(5, R.drawable.msg_unpin, bm.M(54.0f));
            this.g0 = t.f(6, R.drawable.msg_mute, bm.M(54.0f));
            this.h0 = t.g(7, R.drawable.msg_delete, bm.M(54.0f), hi6.M0(2131751557, null));
            t7 g = t.g(12, R.drawable.msg_archive_hide, bm.M(54.0f), hi6.M0(2131749046, null));
            this.i0 = g;
            g.setVisibility(8);
            t7 g2 = t.g(13, R.drawable.msg_archive_show, bm.M(54.0f), hi6.M0(2131744987, null));
            this.j0 = g2;
            g2.setVisibility(8);
            t7 g3 = t.g(0, R.drawable.ic_ab_other, bm.M(54.0f), hi6.M0(2131754834, null));
            this.n0 = g3;
            this.k0 = g3.e(8, R.drawable.msg_markread, hi6.M0(2131748399, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, hi6.M0(2131751998, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, hi6.M0(2131745723, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        rv7.e().k(rv7.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            z8cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = z8cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (bf2.y(15, M0) && !f.hidden) {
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
        c8 c8Var = this.k0;
        if (i3 > 0) {
            c8Var.setVisibility(0);
            str = null;
            this.k0.k(hi6.M0(2131748399, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(hi6.M0(2131752124, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(hi6.M0(2131752134, str));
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
            TLRPC.TL_forumTopic f2 = z8cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (bf2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (bf2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(hi6.M0(i7 > 1 ? 2131751997 : 2131751998, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? hi6.M0(2131745722, null) : hi6.M0(2131745723, null));
        this.h0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.i0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.j0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.n0.m();
        W0();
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, i86, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(boolean z) {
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
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (rlc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (bf2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = d37.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = d37.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(hi6.M0(2131745892, null));
            } else if (this.w0) {
                this.f.setTitle(hi6.M0(2131746071, null));
            } else if (this.y0) {
                this.f.setTitle(hi6.M0(2131752952, null));
            } else {
                aa2 aa2Var = this.f;
                if (this.v0) {
                    aa2Var.setTitle(hi6.M0(2131750529, null));
                } else {
                    aa2Var.setTitle(hi6.M0(2131745283, null));
                }
            }
            this.q0.setVisibility(8);
            aa2 aa2Var2 = this.f;
            if (aa2Var2 != null && aa2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = bm.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = M04 == null ? hi6.M0(2131748497, str) : bf2.t0(M04) ? hi6.M0(2131748356, str).toLowerCase() : hi6.M0(2131748359, str).toLowerCase();
                } else {
                    M0 = hi6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = hi6.M0(2131748497, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = lj7.s1(this.currentAccount).Z3.getLong(d37.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !bf2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!bf2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    ekc ekcVar = this.M;
                    if (z8) {
                        ekcVar.setText(hi6.M0(2131752361, r12));
                    } else {
                        ekcVar.setText(hi6.M0(2131752363, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                bm.W3(this.o0, z4, 0.5f, z3, z7);
                bm.W3(this.M, z4 ^ z3, 0.5f, z3, z7);
                O0(0);
            }
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    j09 j09Var = this.p0;
                    if (z7) {
                        j09Var.animate().translationY(z2 ? 0.0f : bm.M(53.0f)).setListener(new k9c(this, z2, (byte) 1));
                    } else {
                        j09Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : bm.M(53.0f));
                    }
                }
                D0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!bf2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((bf2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !bf2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || bf2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || bf2.N(M02)) ? 8 : 0);
                V0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                B0(false);
            }
            this.M.setText(hi6.M0(2131745843, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            bm.W3(this.o0, false, 0.5f, true, false);
            bm.W3(this.M, true, 0.5f, true, false);
            O0(1);
        } else {
            this.M.a(hi6.M0(2131752359, r12), z7);
            this.M.setEnabled(false);
            bm.W3(this.o0, false, 0.5f, true, z7);
            bm.W3(this.M, true, 0.5f, true, z7);
            O0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        D0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!bf2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((bf2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !bf2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || bf2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || bf2.N(M02)) ? 8 : 0);
        V0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        B0(false);
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(cyb.mf));
        this.h.updateColors();
        j09 j09Var = this.p0;
        int i = cyb.X5;
        j09Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(cyb.m8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        if (this.R == null) {
            return;
        }
        lj7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (bf2.r0(getMessagesController().M0(Long.valueOf(j))) || !bf2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        I0(!this.L, z);
    }

    public final void W0() {
        boolean z = bf2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            r9c r9cVar = this.r;
            r9cVar.m(0, r9cVar.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e, xp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0(float f) {
        this.X = f;
        Y0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        ctc ctcVar = this.b1;
        if (ctcVar != null) {
            ctcVar.setTranslationY((-bm.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-bm.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float z = io4.z(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(z);
            this.O.setScaleY(z);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(cyb.p8);
        a aVar = this.actionBar;
        int i = cyb.s8;
        aVar.L(hp2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(hp2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(hp2.f(this.X, getThemedColor(cyb.n8), getThemedColor(cyb.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(hp2.f(this.X, getThemedColor(cyb.m8), getThemedColor(cyb.X5)));
    }

    public final void Z0() {
        u42 u42Var = this.E0;
        if (u42Var == null || u42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ip2 ip2Var = new ip2(R.drawable.ic_ab_other, 0);
        ip2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        if (bf2.y(15, f())) {
            this.E0.e.setText(bm.J2(bm.V2(hi6.M0(2131747782, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = hi6.M0(2131750425, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(bm.V2(hi6.a0("NoTopicsDescriptionUser", null, 2131747781, M0)));
    }

    @Override // r02
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        d9c d9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        z8c z8cVar = this.s;
        long j = this.a;
        ArrayList l = z8cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (rlc.w(lj7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new s9c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new s9c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !z8cVar.e(j) && this.W0) {
                arrayList.add(new s9c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                s9c s9cVar = (s9c) arrayList.get(i2);
                if (s9cVar != null && (tL_forumTopic = s9cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            m9c m9cVar = this.O;
            if (m9cVar != null) {
                if (m9cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            r9c r9cVar = this.r;
            if (r9cVar != null) {
                r9cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (d9cVar = this.G) != null) {
                d9cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // r02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        fr5 fr5Var;
        fr5 fr5Var2;
        om3 om3Var = this.N0;
        this.f1 = (om3Var == null || !om3Var.X) ? 0 : bm.M(72.0f);
        om3 om3Var2 = this.N0;
        this.g1 = (om3Var2 == null || !om3Var2.X) ? 0 : bm.M(64.0f);
        i9c i9cVar = new i9c(this, context);
        this.d = i9cVar;
        this.fragmentView = i9cVar;
        ezb.h(cyb.X5, getResourceProvider(), i9cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!bm.R1() || ((fr5Var2 = this.parentLayout) != null && ((ActionBarLayout) fr5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new l9c(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: a9c
            public final /* synthetic */ z9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                z9c z9cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        break;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        break;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var3 = z9cVar.N0;
                        if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 x = this.actionBar.x();
        byte b3 = 24;
        final byte b4 = 4;
        if (this.N0 != null) {
            t7 a = x.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: a9c
                public final /* synthetic */ z9c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    z9c z9cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!z9cVar.t0) {
                                z9cVar.M0(false);
                                break;
                            }
                            break;
                        case 1:
                            z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                            break;
                        case 2:
                            z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                            z9cVar.T0(false);
                            break;
                        case 3:
                            z9cVar.finishPreviewFragment();
                            break;
                        default:
                            om3 om3Var3 = z9cVar.N0;
                            if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = x.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new y20(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(hi6.M0(2131745476, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            ezb.X(searchField, cyb.A6, getResourceProvider());
            ezb.D(searchField, cyb.Bj, getResourceProvider());
            ezb.v(searchField, cyb.He, getResourceProvider());
        }
        boolean z2 = x.c;
        a aVar = x.b;
        t7 b5 = x.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.r0 : aVar.q0, null, bm.M(48.0f), null, null);
        this.r0 = b5;
        b5.setContentDescription(hi6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, hi6.M0(2131743562, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, hi6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new db9(R.raw.boosts, bm.M(24.0f), bm.M(24.0f)), hi6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, hi6.M0(2131751661, null));
        this.V = this.r0.e(15, R.drawable.msg_report, hi6.M0(2131745870, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, hi6.M0(2131748708, null), true, false, null);
        aa2 aa2Var = new aa2(context, this, false, this.resourceProvider);
        this.f = aa2Var;
        aa2Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        this.f.setOccupyStatusBar((!bm.R1() || ((fr5Var = this.parentLayout) != null && ((ActionBarLayout) fr5Var).b)) && !this.inPreviewMode);
        aa2 aa2Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z = true;
        } else {
            f = 16.0f;
            z = false;
        }
        aa2Var2.b = z;
        aa2Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, h3f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.O = new m9c(this, context);
        gtc gtcVar = new gtc(this.d);
        ViewGroup viewGroup = this.d;
        tm0 tm0Var = this.m1;
        tm0Var.h = gtcVar;
        tm0Var.i = viewGroup;
        m9c m9cVar = this.O;
        om3 om3Var3 = this.N0;
        if (om3Var3 != null) {
            viewGroup = (ViewGroup) om3Var3.getFragmentView();
        }
        m9c m9cVar2 = this.O;
        Objects.requireNonNull(m9cVar2);
        this.n1 = new urc(m9cVar, viewGroup, new ri5(m9cVar2, (byte) 2));
        this.O.I0(new ms4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ns4 c = os4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, bm.M(2.0f), bm.M(f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        sk3 sk3Var = new sk3(this, bm.J2(hi6.M0(2131754714, null), spannableString, "#"), bm.J2(hi6.M0(2131754716, null), spannableString, "#"));
        this.x = sk3Var;
        sk3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        o9c o9cVar = new o9c(this);
        this.O.setHideIfEmpty(false);
        o9cVar.m = false;
        o9cVar.C = false;
        m9c m9cVar3 = this.O;
        this.J0 = o9cVar;
        m9cVar3.setItemAnimator(o9cVar);
        this.O.setOnScrollListener(new p9c(this, b2));
        m9c m9cVar4 = this.O;
        m9cVar4.X1 = true;
        m9cVar4.Y1 = false;
        hf9 hf9Var = new hf9(m9cVar4, true);
        this.L0 = hf9Var;
        this.O.setItemsEnterAnimator(hf9Var);
        this.O.setOnItemClickListener(new gc9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new b9c(this));
        this.O.setOnScrollListener(new p9c(this, b));
        m9c m9cVar5 = this.O;
        d9c d9cVar = new d9c(this);
        this.G = d9cVar;
        m9cVar5.setLayoutManager(d9cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.k(new e9c(this));
        y9c y9cVar = new y9c(this);
        this.Q = y9cVar;
        f9c f9cVar = new f9c(this, y9cVar);
        this.P = f9cVar;
        f9cVar.h(this.O);
        this.d.addView(this.O, h3f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        vt4 vt4Var = new vt4(this.resourceProvider, getParentActivity(), false);
        this.h = vt4Var;
        this.d.addView(vt4Var, vt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: a9c
            public final /* synthetic */ z9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                z9c z9cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        break;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        break;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.h.setContentDescription(hi6.M0(2131751661, null));
        qo4 qo4Var = new qo4(context, null);
        qo4Var.setViewType(24);
        qo4Var.setVisibility(8);
        qo4Var.x = true;
        d8c d8cVar = new d8c(context, b);
        TextView textView = new TextView(context);
        d8cVar.d = textView;
        if (hi6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new ip2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) hi6.M0(2131743815, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131743815, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new ip2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        ezb.X(textView, cyb.s6, getResourceProvider());
        boolean z3 = hi6.a0;
        d8cVar.addView(textView, h3f.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = d8cVar;
        textView.setAlpha(0.0f);
        u42 u42Var = new u42(this, context, qo4Var);
        this.E0 = u42Var;
        try {
            u42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(hi6.M0(2131747784, null));
        Z0();
        this.n.addView(qo4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new j09(context, (byte) 18);
        ekc ekcVar = new ekc(context);
        this.M = ekcVar;
        this.p0.addView(ekcVar);
        this.d.addView(this.p0, h3f.e(-1, 51, 80));
        this.M.setOnClickListener(new g9c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, h3f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(hi6.M0(2131752000, null));
        ImageView imageView2 = this.X0;
        int i = cyb.Oe;
        imageView2.setBackground(uxb.c(null, uxb.b(getThemedColor(i))));
        ezb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, h3f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: a9c
            public final /* synthetic */ z9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                z9c z9cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        break;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        break;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        iib iibVar = new iib((byte) 4, context, this);
        this.e = iibVar;
        if (this.N0 == null) {
            this.d.addView(iibVar, h3f.e(-1, -1, rv7.D1));
        }
        v9c v9cVar = new v9c(this, context);
        this.s0 = v9cVar;
        v9cVar.setVisibility(8);
        this.e.addView(this.s0, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        v9c v9cVar2 = this.s0;
        int i2 = cyb.X5;
        ezb.h(i2, getResourceProvider(), v9cVar2);
        this.actionBar.setDrawBlurBackground(new b9c(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        rm3 rm3Var = new rm3(context);
        this.V0 = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        rm0 c2 = tm0Var.c(this.V0, q4e.n(this.resourceProvider), false);
        ct8.s(c2, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c2);
        this.V0.setOnAnimatedHeightChangedListener(new ms4(this, b));
        this.d.addView(this.V0, h3f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f2 = f();
        if (f2 != null) {
            w02 w02Var = new w02(this, f2);
            this.S0 = w02Var;
            this.V0.addView(w02Var.b(), h3f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            w02 w02Var2 = this.S0;
            w02Var2.m = new b9c(this);
            TLRPC.ChatFull chatFull = this.K;
            w02Var2.j = chatFull;
            if (chatFull != null) {
                w02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            ma1 ma1Var = new ma1(this, context, this);
            this.H0 = ma1Var;
            this.G0.addView(ma1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c3 = h3f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        A0();
        pz8 pz8Var = new pz8((byte) 15, context, this);
        this.Q0 = pz8Var;
        pz8Var.setForeground(new ColorDrawable(hp2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: a9c
            public final /* synthetic */ z9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                z9c z9cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        break;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        break;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof om3) {
                    om3 om3Var4 = (om3) eVar;
                    if (om3Var4.K3()) {
                        yl7 yl7Var = om3Var4.r2;
                        if (yl7Var.a == j) {
                            this.R0 = yl7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            a1(false, false);
        }
        T0(false);
        U0();
        if (bf2.R(f())) {
            getMessagesController().G0().a(j, new hp9(this, (byte) 24));
        }
        View view = this.fragmentView;
        b9c b9cVar = new b9c(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(view, b9cVar);
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = rv7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                T0(false);
                w02 w02Var = this.S0;
                if (w02Var != null) {
                    w02Var.j = chatFull2;
                    w02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                B0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == rv7.A5) {
            T0(false);
        } else if (i == rv7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == rv7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = lj7.w5;
            if (intValue == 8192) {
                T0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                a1(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == rv7.r) {
            a1(false, false);
        } else if (i == rv7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ma1 ma1Var = this.H0;
                if (ma1Var != null) {
                    ma1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == rv7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != rv7.w5 && i == rv7.s) {
            removeSelfFromStack(true);
        }
        if (i == rv7.j0 && getParentActivity() != null && this.inPreviewMode && bm.R1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.R0 != 0) {
                    this.R0 = 0L;
                    a1(false, false);
                    return;
                }
                return;
            }
            if (this.R0 != longValue2) {
                this.R0 = longValue2;
                a1(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // r02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // r02
    public final ze2 getGroupCall() {
        ze2 ze2Var = this.I0;
        if (ze2Var == null || !(ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return ze2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v9c v9cVar = this.s0;
        if (v9cVar != null && v9cVar.a0 != null) {
            int i = ub5.h;
        }
        return arrayList;
    }

    @Override // r02
    public final TLRPC.User h() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? cyb.X5 : cyb.m8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(cyb.q8);
        }
        return hp2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // xp6
    public final m55 j() {
        return this.j1;
    }

    @Override // r02
    public final boolean o() {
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
            E0();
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
        lj7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        rv7.f(this.currentAccount).b(this, rv7.A5);
        rv7.f(this.currentAccount).b(this, rv7.s3);
        rv7.f(this.currentAccount).b(this, rv7.V);
        rv7.f(this.currentAccount).b(this, rv7.v5);
        rv7.f(this.currentAccount).b(this, 2);
        rv7.f(this.currentAccount).b(this, rv7.r);
        rv7.f(this.currentAccount).b(this, rv7.x2);
        rv7.f(this.currentAccount).b(this, rv7.h0);
        rv7.f(this.currentAccount).b(this, rv7.w5);
        rv7.f(this.currentAccount).b(this, rv7.s);
        rv7.f(this.currentAccount).b(this, rv7.j0);
        a1(false, false);
        maa.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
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
        rv7.f(this.currentAccount).n(this, rv7.A5);
        rv7.f(this.currentAccount).n(this, rv7.s3);
        rv7.f(this.currentAccount).n(this, rv7.V);
        rv7.f(this.currentAccount).n(this, rv7.v5);
        rv7.f(this.currentAccount).n(this, 2);
        rv7.f(this.currentAccount).n(this, rv7.r);
        rv7.f(this.currentAccount).n(this, rv7.x2);
        rv7.f(this.currentAccount).n(this, rv7.h0);
        rv7.f(this.currentAccount).n(this, rv7.w5);
        rv7.f(this.currentAccount).n(this, rv7.s);
        rv7.f(this.currentAccount).n(this, rv7.j0);
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        om3 om3Var = this.N0;
        if (om3Var == null || om3Var.H3 == null) {
            return;
        }
        om3Var.getActionBar().setSearchAvatarImageView(null);
        this.N0.H3.N = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().j4.r;
        long j = this.a;
        int i = longSparseIntArray.get(j, 0) - 1;
        longSparseIntArray.put(j, i >= 0 ? i : 0);
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        z8c z8cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = z8cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        z8cVar.y(j, true);
        this.H = false;
        bm.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new dz(this, (byte) 24));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (goa.o() == 0 || !this.U0) {
            return;
        }
        Q0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        i55 i55Var = this.l1;
        if (i55Var != null) {
            i55Var.a(getThemedColor(cyb.X5));
        }
        if (this.X0 != null && (b = uxb.b(getThemedColor(cyb.Oe))) != this.r1) {
            this.r1 = b;
            cyb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(cyb.A8), true);
            this.actionBar.N(getThemedColor(cyb.y8), false, true);
            this.actionBar.N(getThemedColor(cyb.z8), true, true);
            this.actionBar.O(getThemedColor(cyb.C5), true);
        }
        pz8 pz8Var = this.Q0;
        if (pz8Var != null && (pz8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(hp2.o(getThemedColor(cyb.X5), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(cyb.X5));
            }
            sk3 sk3Var = this.x;
            if (sk3Var != null) {
                sk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(cyb.s8));
            }
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(cyb.He));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        gl3 gl3Var;
        pz8 pz8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (pz8Var = this.Q0) != null) {
            if (pz8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            B0(false);
        }
        this.P0.e();
        if (z) {
            return;
        }
        if (this.u0 && this.I) {
            removeSelfFromStack();
            om3 om3Var = this.M0;
            if (om3Var != null) {
                om3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            om3 om3Var2 = this.N0;
            if (om3Var2 == null || (gl3Var = om3Var2.H3) == null || !gl3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        pz8 pz8Var = this.Q0;
        if (pz8Var == null || pz8Var.getVisibility() != 0) {
            return;
        }
        pz8 pz8Var2 = this.Q0;
        if (z) {
            pz8Var2.setAlpha(1.0f - f);
        } else {
            pz8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            P0(true);
        } else {
            this.U0 = false;
            P0(false);
            Q0(1.0f);
        }
    }

    @Override // r02
    public final aa2 q() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        aa2 aa2Var = this.f;
        if (aa2Var != null) {
            aa2Var.setAlpha(f);
            this.r0.setAlpha(f);
            t7 t7Var = this.q0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        aa2 aa2Var = this.f;
        if (aa2Var != null) {
            aa2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override // xp6
    public final void w() {
        this.O.D0(0);
    }

    public final void y0(boolean z) {
        gl3 gl3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            ctc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                ezb.h(cyb.X5, getResourceProvider(), l);
            }
            this.e.addView(this.b1, h3f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        bm.W3(this.s0, false, 1.0f, true, true);
        om3 om3Var = this.N0;
        if (om3Var != null && (gl3Var = om3Var.H3) != null) {
            gl3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new tjb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            V0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new k9c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(f73.f);
        this.Z0.start();
        rv7.e().k(rv7.w4, Boolean.TRUE);
    }

    public final void z0() {
        st3 st3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (st3Var = this.i1) == null) {
            return;
        }
        int M = bm.M(48.0f);
        int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
        om3 om3Var = this.N0;
        if (om3Var != null) {
            view = om3Var.fragmentView;
            aVar = om3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
        int M3 = measuredHeight - bm.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, ye6.e(262144) ? 0.0f : -bm.M(48.0f));
        st3Var.g(this.N0 != null ? 2 : 1, this.o1);
        st3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // xp6
    public final void H() {
    }

    @Override // r02
    public final void s() {
    }

    @Override // r02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
