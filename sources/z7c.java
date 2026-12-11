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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class z7c extends e implements nu7, r02, ap6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public u42 E0;
    public boolean F;
    public q7c F0;
    public d7c G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public te2 I0;
    public boolean J;
    public o7c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public ce9 L0;
    public eic M;
    public am3 M0;
    public boolean N;
    public am3 N0;
    public m7c O;
    public boolean O0;
    public f7c P;
    public final po P0;
    public y7c Q;
    public ly8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public w02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public dm3 V0;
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
    public brc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public i7c d;
    public NumberTextView d0;
    public w7c d1;
    public pgb e;
    public t7 e0;
    public boolean e1;
    public aa2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public gt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final ct3 i1;
    public t7 j0;
    public final v45 j1;
    public c8 k0;
    public final v45 k1;
    public c8 l0;
    public final s45 l1;
    public c8 m0;
    public final tm0 m1;
    public d6c n;
    public t7 n0;
    public tpc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public dz8 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final r7c r;
    public t7 r0;
    public int r1;
    public final z6c s;
    public v7c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public a8c w;
    public final boolean w0;
    public ek3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public z7c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new r7c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new po(new int[]{ru7.v5});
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
        this.W0 = !xz6.v("topics_end_reached_", r1, getUserConfig().j(), false);
        s45 s45Var = new s45();
        this.l1 = s45Var;
        s45Var.a(getThemedColor(jwb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new tm0(s45Var, s45Var, s45Var);
            return;
        }
        this.i1 = new ct3(false);
        this.j1 = new v45(null);
        v45 v45Var = new v45(null);
        this.k1 = v45Var;
        tm0 tm0Var = new tm0(v45Var, v45Var, v45Var);
        this.m1 = tm0Var;
        tm0Var.k = true;
    }

    public static e G0(li7 li7Var, zk7 zk7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = li7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new hw1(bundle);
            }
            TLRPC.ChatFull N0 = li7Var.N0(j);
            if (N0 == null) {
                N0 = zk7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new hw1(bundle);
            }
        }
        return new z7c(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(li7.s1(launchActivity.P), zk7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((z7c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N0(hw1 hw1Var) {
        if (hw1Var.getParentLayout() == null) {
            return;
        }
        if (hw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) hw1Var.getParentLayout().getFragmentStack().get(hw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof z7c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -hw1Var.a());
        ((ActionBarLayout) hw1Var.getParentLayout()).b(hw1Var.getParentLayout().getFragmentStack().size() - 1, new z7c(bundle));
        hw1Var.Ma = true;
        hw1Var.finishFragment();
    }

    public final void A0() {
        d7c d7cVar;
        z6c z6cVar = this.s;
        long j = this.a;
        if (z6cVar.e(j) || (d7cVar = this.G) == null) {
            return;
        }
        int M0 = d7cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            z6cVar.o(j);
        }
        C0();
    }

    @Override // ap6
    public final v45 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            gtc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            ku2.u(null, 2131748640, m41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        z6c z6cVar = this.s;
        vn6 vn6Var = z6cVar.a;
        LongSparseIntArray longSparseIntArray = z6cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (vn6Var.f(j) == null || ((ArrayList) vn6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((s7c) arrayList.get(0)).c != null && ((s7c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        m7c m7cVar = this.O;
        if (m7cVar != null) {
            m7cVar.P0(m7cVar.D1());
        }
        V0(true);
    }

    @Override // r02
    public final bva D() {
        return this.d;
    }

    public final void D0() {
        am3 am3Var = this.N0;
        if (am3Var != null) {
            int M = am.M(14.0f);
            dm3 dm3Var = am3Var.L1;
            float c = (dm3Var != null ? dm3Var.c(M) : 0.0f) + 0.0f;
            dm3 dm3Var2 = this.V0;
            if (dm3Var2 != null) {
                float M2 = am.M(7.0f);
                dm3 dm3Var3 = this.N0.L1;
                dm3Var2.setTranslationY(c - ((dm3Var3 != null ? dm3Var3.getMetadata().c.a : 0.0f) * M2));
                dm3 dm3Var4 = this.V0;
                int M3 = am.M(14.0f);
                int M4 = am.M(7.0f);
                r2 = dm3Var4.c(am.X1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            dm3 dm3Var5 = this.V0;
            if (dm3Var5 != null) {
                r2 = 0.0f + dm3Var5.c(am.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? am.M(51.0f) : 0));
    }

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        am.Y3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = jh6.J0(hashSet.size(), "DeleteTopics");
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            ceVar.U = jh6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            ceVar.U = jh6.M0(2131751456, null);
        }
        alertDialog$Builder.j(jh6.M0(2131751557, null), new lu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new xpb((byte) 20));
        ceVar.show();
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void J0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v() || !(view instanceof w7c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((w7c) view).N;
        li7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? fi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            a8c a8cVar = this.w;
            if (a8cVar != null) {
                c8c c8cVar = a8cVar.a;
                Bundle bundle = new Bundle();
                f8c f8cVar = c8cVar.a;
                bundle.putLong("dialog_id", f8cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                z29 z29Var = new z29(bundle, null);
                z29Var.s = new n4a(c8cVar, tL_forumTopic, (byte) 16);
                f8cVar.presentFragment(z29Var);
            }
            am3 am3Var = this.M0;
            if (am3Var != null) {
                am3Var.k3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            S0(view);
            return;
        }
        if (this.inPreviewMode && am.R1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof am3) {
                    am3 am3Var2 = (am3) eVar;
                    if (am3Var2.K3()) {
                        yk7 yk7Var = am3Var2.r2;
                        if (yk7Var.a == j2 && yk7Var.b == n) {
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
        zr4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !am.R1() && (view instanceof w7c)) {
            w7c w7cVar = (w7c) view;
            if (w7cVar.Y(f)) {
                R0(w7cVar);
                this.O.N0(true);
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
        li7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ve2.V(f());
        int i = x16.p1;
        x16.z0(parentActivity, this, m41.b0(this), V);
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
            this.M.setTextColorKey(i == 0 ? jwb.sf : jwb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            T0(false);
        }
    }

    public final void P0(boolean z) {
        if (uma.o() == 0) {
            return;
        }
        i7c i7cVar = this.d;
        if (i7cVar != null) {
            if (z) {
                i7cVar.setLayerType(2, null);
                i7cVar.setClipChildren(false);
                i7cVar.setClipToPadding(false);
            } else {
                i7cVar.setLayerType(0, null);
                i7cVar.setClipChildren(true);
                i7cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (uma.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            m7c m7cVar = this.O;
            if (m7cVar != null) {
                float B = xz6.B(1.0f, this.T0, 0.05f, 1.0f);
                m7cVar.setPivotX(0.0f);
                m7cVar.setPivotY(0.0f);
                m7cVar.setScaleX(B);
                m7cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void R0(xh3 xh3Var) {
        boolean z;
        try {
            xh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = xh3Var.N;
        me2 me2Var = new me2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new h7c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(me2Var.f);
        me2Var.o = true;
        long j = this.a;
        long j2 = -j;
        me2Var.e(j2, tL_forumTopic.id, null);
        if (ve2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(jh6.M0(2131751411, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(jh6.M0(2131751412, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(ru7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: c7c
                public final /* synthetic */ z7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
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
            c8Var2.k(jh6.M0(2131743423, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(jh6.M0(2131748041, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(ru7.p2);
        c8Var2.setOnClickListener(new cg((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (ve2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(jh6.M0(2131745739, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(jh6.M0(2131751998, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(ru7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: c7c
                public final /* synthetic */ z7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (ve2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(jh6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(jwb.q7, jwb.p7);
            c8Var4.setMinimumWidth(ru7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: c7c
                public final /* synthetic */ z7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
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
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ru7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, b1f.c(-1.0f, -1));
        }
        hw1 hw1Var = new hw1(xz6.k(j, "chat_id"));
        zr4.a(hw1Var, yk7.a(j2, B2 ? fi3.n(xh3Var.N.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(hw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(View view) {
        w7c w7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z6c z6cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof w7c) || (tL_forumTopic = (w7cVar = (w7c) view).N) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        w7cVar.c0(hashSet.contains(Integer.valueOf(i2)), true);
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.d(null)) {
            s6 u = this.actionBar.u(null);
            if (this.inPreviewMode) {
                u.setBackgroundColor(0);
                u.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(u.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(am.o());
            this.d0.setTextColor(getThemedColor(jwb.y8));
            u.addView(this.d0, b1f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new y52((byte) 27));
            this.e0 = u.f(4, R.drawable.msg_pin, am.M(54.0f));
            this.f0 = u.f(5, R.drawable.msg_unpin, am.M(54.0f));
            this.g0 = u.f(6, R.drawable.msg_mute, am.M(54.0f));
            this.h0 = u.g(7, R.drawable.msg_delete, am.M(54.0f), jh6.M0(2131751557, null));
            t7 g = u.g(12, R.drawable.msg_archive_hide, am.M(54.0f), jh6.M0(2131749055, null));
            this.i0 = g;
            g.setVisibility(8);
            t7 g2 = u.g(13, R.drawable.msg_archive_show, am.M(54.0f), jh6.M0(2131745003, null));
            this.j0 = g2;
            g2.setVisibility(8);
            t7 g3 = u.g(0, R.drawable.ic_ab_other, am.M(54.0f), jh6.M0(2131754834, null));
            this.n0 = g3;
            this.k0 = g3.e(8, R.drawable.msg_markread, jh6.M0(2131748408, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, jh6.M0(2131751998, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, jh6.M0(2131745739, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        ru7.e().k(ru7.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            z6cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = z6cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (ve2.y(15, M0) && !f.hidden) {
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
            this.k0.k(jh6.M0(2131748408, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(jh6.M0(2131752124, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(jh6.M0(2131752134, str));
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
            TLRPC.TL_forumTopic f2 = z6cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (ve2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (ve2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(jh6.M0(i7 > 1 ? 2131751997 : 2131751998, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? jh6.M0(2131745738, null) : jh6.M0(2131745739, null));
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, j76, java.lang.String] */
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
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (rjc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (ve2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = xz6.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = xz6.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(jh6.M0(2131745908, null));
            } else if (this.w0) {
                this.f.setTitle(jh6.M0(2131746087, null));
            } else if (this.y0) {
                this.f.setTitle(jh6.M0(2131752952, null));
            } else {
                aa2 aa2Var = this.f;
                if (this.v0) {
                    aa2Var.setTitle(jh6.M0(2131750529, null));
                } else {
                    aa2Var.setTitle(jh6.M0(2131745299, null));
                }
            }
            this.q0.setVisibility(8);
            aa2 aa2Var2 = this.f;
            if (aa2Var2 != null && aa2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = am.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = M04 == null ? jh6.M0(2131748506, str) : ve2.t0(M04) ? jh6.M0(2131748365, str).toLowerCase() : jh6.M0(2131748368, str).toLowerCase();
                } else {
                    M0 = jh6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = jh6.M0(2131748506, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = li7.s1(this.currentAccount).Z3.getLong(xz6.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !ve2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!ve2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    eic eicVar = this.M;
                    if (z8) {
                        eicVar.setText(jh6.M0(2131752361, r12));
                    } else {
                        eicVar.setText(jh6.M0(2131752363, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                am.W3(this.o0, z4, 0.5f, z3, z7);
                am.W3(this.M, z4 ^ z3, 0.5f, z3, z7);
                O0(0);
            }
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    dz8 dz8Var = this.p0;
                    if (z7) {
                        dz8Var.animate().translationY(z2 ? 0.0f : am.M(53.0f)).setListener(new k7c(this, z2, (byte) 1));
                    } else {
                        dz8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : am.M(53.0f));
                    }
                }
                D0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!ve2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((ve2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ve2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || ve2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || ve2.N(M02)) ? 8 : 0);
                V0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                B0(false);
            }
            this.M.setText(jh6.M0(2131745859, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            am.W3(this.o0, false, 0.5f, true, false);
            am.W3(this.M, true, 0.5f, true, false);
            O0(1);
        } else {
            this.M.a(jh6.M0(2131752359, r12), z7);
            this.M.setEnabled(false);
            am.W3(this.o0, false, 0.5f, true, z7);
            am.W3(this.M, true, 0.5f, true, z7);
            O0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        D0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!ve2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((ve2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ve2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || ve2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || ve2.N(M02)) ? 8 : 0);
        V0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        B0(false);
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(jwb.sf));
        this.h.updateColors();
        dz8 dz8Var = this.p0;
        int i = jwb.d6;
        dz8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(jwb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        if (this.R == null) {
            return;
        }
        li7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (ve2.r0(getMessagesController().M0(Long.valueOf(j))) || !ve2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        I0(!this.L, z);
    }

    public final void W0() {
        boolean z = ve2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            r7c r7cVar = this.r;
            r7cVar.m(0, r7cVar.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e, ap6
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
        brc brcVar = this.b1;
        if (brcVar != null) {
            brcVar.setTranslationY((-am.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-am.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = ah4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(jwb.v8);
        a aVar = this.actionBar;
        int i = jwb.y8;
        aVar.L(vo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.X, getThemedColor(jwb.t8), getThemedColor(jwb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(vo2.f(this.X, getThemedColor(jwb.s8), getThemedColor(jwb.d6)));
    }

    public final void Z0() {
        u42 u42Var = this.E0;
        if (u42Var == null || u42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(R.drawable.ic_ab_other, 0);
        wo2Var.c(am.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        if (ve2.y(15, f())) {
            this.E0.e.setText(am.J2(am.V2(jh6.M0(2131747798, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = jh6.M0(2131750429, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(am.V2(jh6.a0("NoTopicsDescriptionUser", null, 2131747797, M0)));
    }

    @Override // r02
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        d7c d7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        z6c z6cVar = this.s;
        long j = this.a;
        ArrayList l = z6cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (rjc.w(li7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new s7c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new s7c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !z6cVar.e(j) && this.W0) {
                arrayList.add(new s7c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                s7c s7cVar = (s7c) arrayList.get(i2);
                if (s7cVar != null && (tL_forumTopic = s7cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            m7c m7cVar = this.O;
            if (m7cVar != null) {
                if (m7cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            r7c r7cVar = this.r;
            if (r7cVar != null) {
                r7cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (d7cVar = this.G) != null) {
                d7cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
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
        iq5 iq5Var;
        iq5 iq5Var2;
        am3 am3Var = this.N0;
        this.f1 = (am3Var == null || !am3Var.X) ? 0 : am.M(72.0f);
        am3 am3Var2 = this.N0;
        this.g1 = (am3Var2 == null || !am3Var2.X) ? 0 : am.M(64.0f);
        i7c i7cVar = new i7c(this, context);
        this.d = i7cVar;
        this.fragmentView = i7cVar;
        hxb.h(jwb.d6, getResourceProvider(), i7cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!am.R1() || ((iq5Var2 = this.parentLayout) != null && ((ActionBarLayout) iq5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new l7c(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: a7c
            public final /* synthetic */ z7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                z7c z7cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        break;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        break;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        break;
                    default:
                        am3 am3Var3 = z7cVar.N0;
                        if (am3Var3 != null && (t7Var = am3Var3.k0) != null) {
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
            a.setOnClickListener(new View.OnClickListener(this) { // from class: a7c
                public final /* synthetic */ z7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    z7c z7cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!z7cVar.t0) {
                                z7cVar.M0(false);
                                break;
                            }
                            break;
                        case 1:
                            z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                            break;
                        case 2:
                            z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                            z7cVar.T0(false);
                            break;
                        case 3:
                            z7cVar.finishPreviewFragment();
                            break;
                        default:
                            am3 am3Var3 = z7cVar.N0;
                            if (am3Var3 != null && (t7Var = am3Var3.k0) != null) {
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
            this.q0.setSearchFieldHint(jh6.M0(2131745492, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            hxb.X(searchField, jwb.G6, getResourceProvider());
            hxb.D(searchField, jwb.Hj, getResourceProvider());
            hxb.v(searchField, jwb.Ne, getResourceProvider());
        }
        boolean z2 = x.c;
        a aVar = x.b;
        t7 b5 = x.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.r0 : aVar.q0, null, am.M(48.0f), null, null);
        this.r0 = b5;
        b5.setContentDescription(jh6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, jh6.M0(2131743578, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, jh6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new z99(R.raw.boosts, am.M(24.0f), am.M(24.0f)), jh6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, jh6.M0(2131751661, null));
        this.V = this.r0.e(15, R.drawable.msg_report, jh6.M0(2131745886, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, jh6.M0(2131748717, null), true, false, null);
        aa2 aa2Var = new aa2(context, this, false, this.resourceProvider);
        this.f = aa2Var;
        aa2Var.getAvatarImageView().setRoundRadius(am.M(16.0f));
        this.f.setOccupyStatusBar((!am.R1() || ((iq5Var = this.parentLayout) != null && ((ActionBarLayout) iq5Var).b)) && !this.inPreviewMode);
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
        this.actionBar.addView(this.f, 0, b1f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.O = new m7c(this, context);
        frc frcVar = new frc(this.d);
        ViewGroup viewGroup = this.d;
        tm0 tm0Var = this.m1;
        tm0Var.h = frcVar;
        tm0Var.i = viewGroup;
        m7c m7cVar = this.O;
        am3 am3Var3 = this.N0;
        if (am3Var3 != null) {
            viewGroup = (ViewGroup) am3Var3.getFragmentView();
        }
        m7c m7cVar2 = this.O;
        Objects.requireNonNull(m7cVar2);
        this.n1 = new tpc(m7cVar, viewGroup, new uh5(m7cVar2, (byte) 2));
        this.O.H0(new xr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        yr4 d = zr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, am.M(2.0f), am.M(f), am.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        ek3 ek3Var = new ek3(this, am.J2(jh6.M0(2131754714, null), spannableString, "#"), am.J2(jh6.M0(2131754716, null), spannableString, "#"));
        this.x = ek3Var;
        ek3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        o7c o7cVar = new o7c(this);
        this.O.setHideIfEmpty(false);
        o7cVar.m = false;
        o7cVar.C = false;
        m7c m7cVar3 = this.O;
        this.J0 = o7cVar;
        m7cVar3.setItemAnimator(o7cVar);
        this.O.setOnScrollListener(new p7c(this, b2));
        m7c m7cVar4 = this.O;
        m7cVar4.X1 = true;
        m7cVar4.Y1 = false;
        ce9 ce9Var = new ce9(m7cVar4, true);
        this.L0 = ce9Var;
        this.O.setItemsEnterAnimator(ce9Var);
        this.O.setOnItemClickListener(new cb9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new b7c(this));
        this.O.setOnScrollListener(new p7c(this, b));
        m7c m7cVar5 = this.O;
        d7c d7cVar = new d7c(this);
        this.G = d7cVar;
        m7cVar5.setLayoutManager(d7cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new e7c(this));
        y7c y7cVar = new y7c(this);
        this.Q = y7cVar;
        f7c f7cVar = new f7c(this, y7cVar);
        this.P = f7cVar;
        f7cVar.h(this.O);
        this.d.addView(this.O, b1f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -am.M(100.0f);
        gt4 gt4Var = new gt4(this.resourceProvider, getParentActivity(), false);
        this.h = gt4Var;
        this.d.addView(gt4Var, gt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: a7c
            public final /* synthetic */ z7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                z7c z7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        break;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        break;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        break;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        this.h.setContentDescription(jh6.M0(2131751661, null));
        ao4 ao4Var = new ao4(context, null);
        ao4Var.setViewType(24);
        ao4Var.setVisibility(8);
        ao4Var.x = true;
        d6c d6cVar = new d6c(context, b);
        TextView textView = new TextView(context);
        d6cVar.d = textView;
        if (jh6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new wo2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131743831, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131743831, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new wo2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        hxb.X(textView, jwb.y6, getResourceProvider());
        boolean z3 = jh6.a0;
        d6cVar.addView(textView, b1f.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = d6cVar;
        textView.setAlpha(0.0f);
        u42 u42Var = new u42(this, context, ao4Var);
        this.E0 = u42Var;
        try {
            u42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(jh6.M0(2131747800, null));
        Z0();
        this.n.addView(ao4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new dz8(context, (byte) 18);
        eic eicVar = new eic(context);
        this.M = eicVar;
        this.p0.addView(eicVar);
        this.d.addView(this.p0, b1f.e(-1, 51, 80));
        this.M.setOnClickListener(new g7c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(am.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, b1f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(jh6.M0(2131752000, null));
        ImageView imageView2 = this.X0;
        int i = jwb.Ue;
        imageView2.setBackground(awb.c(null, awb.b(getThemedColor(i))));
        hxb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, b1f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: a7c
            public final /* synthetic */ z7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                z7c z7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        break;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        break;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        break;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        pgb pgbVar = new pgb((byte) 4, context, this);
        this.e = pgbVar;
        if (this.N0 == null) {
            this.d.addView(pgbVar, b1f.e(-1, -1, ru7.D1));
        }
        v7c v7cVar = new v7c(this, context);
        this.s0 = v7cVar;
        v7cVar.setVisibility(8);
        this.e.addView(this.s0, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        v7c v7cVar2 = this.s0;
        int i2 = jwb.d6;
        hxb.h(i2, getResourceProvider(), v7cVar2);
        this.actionBar.setDrawBlurBackground(new b7c(this));
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        dm3 dm3Var = new dm3(context);
        this.V0 = dm3Var;
        dm3Var.setPadding(am.M(11.0f), am.M(21.0f), am.M(11.0f), am.M(21.0f));
        rm0 c = tm0Var.c(this.V0, o2e.n(this.resourceProvider), false);
        zr8.r(c, am.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new xr4(this, b));
        this.d.addView(this.V0, b1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f2 = f();
        if (f2 != null) {
            w02 w02Var = new w02(this, f2);
            this.S0 = w02Var;
            this.V0.addView(w02Var.b(), b1f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            w02 w02Var2 = this.S0;
            w02Var2.m = new b7c(this);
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
            ja1 ja1Var = new ja1(this, context, this);
            this.H0 = ja1Var;
            this.G0.addView(ja1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = b1f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = am.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        A0();
        ly8 ly8Var = new ly8((byte) 15, context, this);
        this.Q0 = ly8Var;
        ly8Var.setForeground(new ColorDrawable(vo2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: a7c
            public final /* synthetic */ z7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                z7c z7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        break;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        break;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        break;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && am.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof am3) {
                    am3 am3Var4 = (am3) eVar;
                    if (am3Var4.K3()) {
                        yk7 yk7Var = am3Var4.r2;
                        if (yk7Var.a == j) {
                            this.R0 = yk7Var.b;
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
        if (ve2.R(f())) {
            getMessagesController().G0().a(j, new ox9(this, (byte) 22));
        }
        View view = this.fragmentView;
        b7c b7cVar = new b7c(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view, b7cVar);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = ru7.V;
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
        } else if (i == ru7.A5) {
            T0(false);
        } else if (i == ru7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == ru7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = li7.w5;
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
        } else if (i == ru7.r) {
            a1(false, false);
        } else if (i == ru7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == ru7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != ru7.w5 && i == ru7.s) {
            removeSelfFromStack(true);
        }
        if (i == ru7.j0 && getParentActivity() != null && this.inPreviewMode && am.R1()) {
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
    public final te2 getGroupCall() {
        te2 te2Var = this.I0;
        if (te2Var == null || !(te2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return te2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v7c v7cVar = this.s0;
        if (v7cVar != null && v7cVar.a0 != null) {
            int i = ab5.h;
        }
        return arrayList;
    }

    @Override // r02
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? jwb.d6 : jwb.s8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(jwb.w8);
        }
        return vo2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ap6
    public final v45 j() {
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
                this.actionBar.F(this.q0.T(false));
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
            aVar.s(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        li7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        ru7.f(this.currentAccount).b(this, ru7.A5);
        ru7.f(this.currentAccount).b(this, ru7.s3);
        ru7.f(this.currentAccount).b(this, ru7.V);
        ru7.f(this.currentAccount).b(this, ru7.v5);
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.r);
        ru7.f(this.currentAccount).b(this, ru7.x2);
        ru7.f(this.currentAccount).b(this, ru7.h0);
        ru7.f(this.currentAccount).b(this, ru7.w5);
        ru7.f(this.currentAccount).b(this, ru7.s);
        ru7.f(this.currentAccount).b(this, ru7.j0);
        a1(false, false);
        e9a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ve2.T(M0)) {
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
        ru7.f(this.currentAccount).n(this, ru7.A5);
        ru7.f(this.currentAccount).n(this, ru7.s3);
        ru7.f(this.currentAccount).n(this, ru7.V);
        ru7.f(this.currentAccount).n(this, ru7.v5);
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.r);
        ru7.f(this.currentAccount).n(this, ru7.x2);
        ru7.f(this.currentAccount).n(this, ru7.h0);
        ru7.f(this.currentAccount).n(this, ru7.w5);
        ru7.f(this.currentAccount).n(this, ru7.s);
        ru7.f(this.currentAccount).n(this, ru7.j0);
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ve2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        am3 am3Var = this.N0;
        if (am3Var == null || am3Var.H3 == null) {
            return;
        }
        am3Var.getActionBar().setSearchAvatarImageView(null);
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
        z6c z6cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = z6cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        z6cVar.y(j, true);
        this.H = false;
        am.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new cz(this, (byte) 23));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (uma.o() == 0 || !this.U0) {
            return;
        }
        Q0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        s45 s45Var = this.l1;
        if (s45Var != null) {
            s45Var.a(getThemedColor(jwb.d6));
        }
        if (this.X0 != null && (b = awb.b(getThemedColor(jwb.Ue))) != this.r1) {
            this.r1 = b;
            jwb.H1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(jwb.G8), true);
            this.actionBar.N(getThemedColor(jwb.E8), false, true);
            this.actionBar.N(getThemedColor(jwb.F8), true, true);
            this.actionBar.O(getThemedColor(jwb.I5), true);
        }
        ly8 ly8Var = this.Q0;
        if (ly8Var != null && (ly8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(vo2.o(getThemedColor(jwb.d6), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(jwb.d6));
            }
            ek3 ek3Var = this.x;
            if (ek3Var != null) {
                ek3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(jwb.y8));
            }
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(jwb.Ne));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sk3 sk3Var;
        ly8 ly8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ly8Var = this.Q0) != null) {
            if (ly8Var.getParent() != null) {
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
            am3 am3Var = this.M0;
            if (am3Var != null) {
                am3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            am3 am3Var2 = this.N0;
            if (am3Var2 == null || (sk3Var = am3Var2.H3) == null || !sk3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ly8 ly8Var = this.Q0;
        if (ly8Var == null || ly8Var.getVisibility() != 0) {
            return;
        }
        ly8 ly8Var2 = this.Q0;
        if (z) {
            ly8Var2.setAlpha(1.0f - f);
        } else {
            ly8Var2.setAlpha(f);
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
    public final aa2 r() {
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
            this.f.setTranslationX((1.0f - f) * am.M(40.0f));
        }
    }

    @Override // ap6
    public final void w() {
        this.O.C0(0);
    }

    public final void y0(boolean z) {
        sk3 sk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 8;
        byte b2 = 0;
        if (this.b1 == null) {
            brc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                hxb.h(jwb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, b1f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        am.W3(this.s0, false, 1.0f, true, true);
        am3 am3Var = this.N0;
        if (am3Var != null && (sk3Var = am3Var.H3) != null) {
            sk3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new pmb(this, b));
        this.s0.setVisibility(0);
        if (z) {
            am.Y2(getParentActivity(), this.classGuid);
            V0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new k7c(this, z, b2));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(r63.f);
        this.Z0.start();
        ru7.e().k(ru7.w4, Boolean.TRUE);
    }

    public final void z0() {
        ct3 ct3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (ct3Var = this.i1) == null) {
            return;
        }
        int M = am.M(48.0f);
        int M2 = am.M(48.0f) + ((int) this.V0.c(am.M(14.0f)));
        am3 am3Var = this.N0;
        if (am3Var != null) {
            view = am3Var.fragmentView;
            aVar = am3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - am.M(8.0f);
        int M3 = measuredHeight - am.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, ae6.e(262144) ? 0.0f : -am.M(48.0f));
        ct3Var.g(this.N0 != null ? 2 : 1, this.o1);
        ct3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // ap6
    public final void G() {
    }

    @Override // r02
    public final void s() {
    }

    @Override // r02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
