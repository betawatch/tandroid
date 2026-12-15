// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zk4 extends FrameLayout implements xxb, ov7, qb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ql4 E;
    public long F;
    public long G;
    public long H;
    public long I;
    public String J;
    public boolean K;
    public final Activity L;
    public final e M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public int S;
    public final rk4 T;
    public final sk4 U;
    public final xk4 V;
    public final uk4 W;
    public final on0 a;
    public final wk4 a0;
    public final cv b;
    public final uk4 b0;
    public final xcb c;
    public final uk4 c0;
    public dg9 d;
    public final ArrayList d0;
    public ik4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final ex3 g0;
    public final SparseArray h;
    public final lk4 h0;
    public pk4 i0;
    public g6a j0;
    public final ob6 k0;
    public final mk4 l0;
    public final qo m0;
    public final ArrayList n;
    public final qk4 n0;
    public final wy3 o0;
    public yk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public zk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new on0(0, this, f73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new rk4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new ex3(this, (byte) 5);
        this.h0 = new lk4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new wy3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        gzb.h(eyb.X5, null, this);
        cv cvVar = new cv((byte) 20, (Context) parentActivity, (Object) this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new w64(this));
        ob6 ob6Var = new ob6();
        this.k0 = ob6Var;
        cvVar.setLayoutManager(ob6Var);
        mk4 mk4Var = new mk4((byte) 0, parentActivity, this);
        this.l0 = mk4Var;
        addView(mk4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new nk4(this));
        qk4 qk4Var = new qk4(parentActivity);
        this.n0 = qk4Var;
        String u = ii6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(qk4Var.c, u)) {
            qk4Var.c = u;
            qk4Var.a.t(u, true, true);
        }
        addView(qk4Var, j3f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new sk4(this);
        this.V = new xk4(this, getContext());
        this.W = new uk4(this, getContext(), 1);
        this.a0 = new wk4(this, getContext());
        this.b0 = new uk4(this, getContext(), 4);
        this.c0 = new uk4(this, getContext(), 2);
        xcb xcbVar = new xcb(parentActivity, mk4Var, 1, null);
        this.c = xcbVar;
        addView(xcbVar);
        cvVar.setEmptyView(xcbVar);
        xcbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(bb7 bb7Var, boolean z) {
        return c(bb7Var, z, 0, null);
    }

    public static CharSequence c(bb7 bb7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (bb7Var == null || (message = bb7Var.k) == null) {
            return "";
        }
        if (bb7.c4(message)) {
            da9 c = ea9.f(bb7Var.K1).c(bb7.J1(bb7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (bb7Var.s4()) {
            return bb7Var.b1 ? ii6.M0(2131744818, null) : bb7Var.U0 ? ii6.M0(2131744819, null) : ii6.M0(2131744820, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = t0;
        if (spannableStringBuilderArr[i] == null) {
            spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
            if (i == 0) {
                i2 = R.drawable.attach_arrow_right;
            } else if (i == 1) {
                i2 = R.drawable.msg_mini_arrow_mediathin;
            } else {
                if (i != 2) {
                    return "";
                }
                i2 = R.drawable.msg_mini_arrow_mediabold;
            }
            ip2 ip2Var = new ip2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                ip2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = bb7Var.k;
        if (message2.saved_peer_id != null) {
            if (bb7Var.Q1() >= 0) {
                user = mj7.s1(glc.t0).X1(Long.valueOf(bb7Var.Q1()));
                M0 = null;
            } else if (bb7Var.Q1() < 0) {
                M0 = mj7.s1(glc.t0).M0(Long.valueOf(-bb7Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? mj7.s1(glc.t0).X1(Long.valueOf(bb7Var.k.from_id.user_id)) : null;
            M0 = bb7Var.k.from_id.chat_id != 0 ? mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = bb7Var.k.from_id.channel_id != 0 ? mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.channel_id)) : null;
            }
            M02 = bb7Var.k.peer_id.channel_id != 0 ? mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = bb7Var.k.peer_id.chat_id != 0 ? mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.chat_id)) : null;
            }
            if (!bf2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (bf2.c0(M02) && (f2 = mj7.s1(glc.t0).j4.f(M02.id, bb7.c2(bb7Var.K1, bb7Var.k, true, false))) != null) {
                    charSequence2 = ps4.j(f2, null, null);
                }
                CharSequence m = ry3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(ry3.m(tlc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = ry3.m(tlc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (bf2.c0(M0) && (f = mj7.s1(glc.t0).j4.f(M0.id, bb7.c2(bb7Var.K1, bb7Var.k, true, false))) != null) {
                charSequence3 = ps4.j(f, null, null);
            }
            charSequence = ry3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        qk4 qk4Var = this.n0;
        qk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        qk4Var.setAlpha(f);
        qk4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
        hashSet.add(Integer.valueOf(eyb.e7));
        hashSet.add(Integer.valueOf(eyb.N8));
        hashSet.add(Integer.valueOf(eyb.W8));
        hashSet.add(Integer.valueOf(eyb.X8));
        hashSet.add(Integer.valueOf(eyb.w9));
        hashSet.add(Integer.valueOf(eyb.v9));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.u9));
        hashSet.add(Integer.valueOf(eyb.s9));
        hashSet.add(Integer.valueOf(eyb.r9));
        hashSet.add(Integer.valueOf(eyb.q9));
        hashSet.add(Integer.valueOf(eyb.p9));
        hashSet.add(Integer.valueOf(eyb.o9));
        hashSet.add(Integer.valueOf(eyb.n9));
        hashSet.add(Integer.valueOf(eyb.m9));
        hashSet.add(Integer.valueOf(eyb.k9));
        hashSet.add(Integer.valueOf(eyb.j9));
        hashSet.add(Integer.valueOf(eyb.d9));
        hashSet.add(Integer.valueOf(eyb.g9));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.c9));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.V8));
        hashSet.add(Integer.valueOf(eyb.U8));
        hashSet.add(Integer.valueOf(eyb.Q8));
        hashSet.add(Integer.valueOf(eyb.P8));
        hashSet.add(Integer.valueOf(eyb.O8));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.si));
        hashSet.add(Integer.valueOf(eyb.ti));
        hashSet.add(Integer.valueOf(eyb.E6));
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.kj));
        hashSet.add(Integer.valueOf(eyb.ri));
        hashSet.add(Integer.valueOf(eyb.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (bf2.S(glc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        dg9 dg9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            bb7 bb7Var = (bb7) arrayList2.get(i2);
            TLRPC.Message message = bb7Var.k;
            String str = bb7Var.Y;
            long B0 = bb7.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (bb7Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(bb7Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(bb7Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.P--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (dg9Var = this.d) == null) {
            return;
        }
        dg9Var.f();
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.n4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof ki3) {
                    ((ki3) cvVar.getChildAt(i3)).i0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, bb7 bb7Var, int i2) {
        String str;
        if (bb7Var != null) {
            if (this.p0.u()) {
                this.p0.i(bb7Var, view, i2);
                return;
            }
            if (view instanceof ki3) {
                this.p0.p(bb7Var);
                return;
            }
            byte b = this.E.d;
            lk4 lk4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, lk4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof foa) {
                    ((foa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof joa) {
                    joa joaVar = (joa) view;
                    TLRPC.Document F0 = bb7Var.F0();
                    if (!joaVar.H) {
                        if (joaVar.G) {
                            xf4.H(k5.a(glc.t0).a).g(F0);
                            joaVar.f(true);
                            return;
                        } else {
                            bb7 message = joaVar.getMessage();
                            message.P = true;
                            xf4.H(k5.a(glc.t0).a).Z(F0, message, 0, 0);
                            joaVar.f(true);
                            return;
                        }
                    }
                    if (!bb7Var.x()) {
                        bm.t2(bb7Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(bb7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, lk4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = jo4.t(bb7Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, lk4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = bb7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(bb7Var) == null) {
                                eVar.createArticleViewer(false).L(bb7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            ky3.D0(this.M, bb7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((moa) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final void f(bb7 bb7Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.h();
        }
        if (this.p0.u()) {
            this.p0.i(bb7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<izb> getThemeDescriptions() {
        ArrayList<izb> arrayList = new ArrayList<>();
        arrayList.add(new izb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        arrayList.add(new izb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.U6));
        int i = eyb.c7;
        cv cvVar = this.b;
        arrayList.add(new izb(cvVar, TLObject.FLAG_13, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        int i2 = eyb.e7;
        arrayList.add(new izb(cvVar, TLObject.FLAG_14, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(cvVar, 8, new Class[]{joa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (hzb) null, eyb.ij));
        arrayList.add(new izb(cvVar, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, eyb.b6));
        arrayList.add(new izb(cvVar, TLObject.FLAG_13, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cvVar, TLObject.FLAG_14, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(cvVar, TLObject.FLAG_13, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cvVar, TLObject.FLAG_14, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        xcb xcbVar = this.c;
        arrayList.add(new izb(xcbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
        arrayList.add(new izb(xcbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [ik4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final ql4 ql4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (ql4Var == null ? (byte) -1 : ql4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = ql4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ik4 ik4Var = this.e;
        if (ik4Var != null) {
            bm.r(ik4Var);
        }
        ex3 ex3Var = this.g0;
        bm.r(ex3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        xcb xcbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (ql4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            xcbVar.setVisibility(0);
            dg9 dg9Var = this.d;
            if (dg9Var != null) {
                dg9Var.f();
            }
            this.Q++;
            cv cvVar = this.b;
            if (cvVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                cvVar.getPinnedHeader().setAlpha(0.0f);
            } else {
                arrayList = arrayList4;
            }
            arrayList3.clear();
            arrayList2.clear();
            if (!z4) {
                return;
            }
        } else if (z2 && !arrayList4.isEmpty()) {
            return;
        } else {
            arrayList = arrayList4;
        }
        this.N = true;
        dg9 dg9Var2 = this.d;
        if (dg9Var2 != null) {
            dg9Var2.f();
        }
        if (!z5) {
            ex3Var.run();
            xcbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            pk4 pk4Var = this.i0;
            if (pk4Var != null) {
                ((tj3) pk4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = glc.t0;
        ?? r0 = new Runnable() { // from class: ik4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                final zk4 zk4Var = zk4.this;
                ArrayList arrayList5 = zk4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final ql4 ql4Var2 = ql4Var;
                int i7 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        j5 = j10;
                        i3 = i7;
                        i4 = z7 ? 1 : 0;
                        j6 = j9;
                        i5 = 20;
                        i6 = 1;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        i5 = 20;
                        j5 = j10;
                        i3 = i7;
                        i6 = 1;
                        am7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = ql4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ql4Var2.e;
                    tL_messages_searchGlobal2.community = mj7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(zk4Var.x) && !arrayList5.isEmpty()) {
                        bb7 bb7Var = (bb7) o40.h(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = bb7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = zk4Var.w;
                        tL_messages_searchGlobal2.offset_peer = mj7.s1(i3).j1(bb7.C1(bb7Var.k.peer_id));
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    tL_messages_searchGlobal2.flags |= i6;
                    tL_messages_searchGlobal2.folder_id = i4;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                } else {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str5;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = ql4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ql4Var2.e;
                    tL_messages_search.peer = mj7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(zk4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((bb7) o40.h(1, arrayList5)).f1();
                            i3 = i7;
                            j6 = j9;
                            tL_messages_searchGlobal = tL_messages_search;
                        }
                    } else {
                        str5 = str5;
                    }
                    tL_messages_search.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    tL_messages_searchGlobal = tL_messages_search;
                }
                final ArrayList arrayList8 = arrayList6;
                zk4Var.x = str5;
                zk4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                sl4.I1(zk4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new smc() { // from class: jk4
                    @Override // smc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                bb7 bb7Var2 = new bb7(i10, messages_messages.messages.get(i11), false, true);
                                bb7Var2.O5(str7, true);
                                arrayList10.add(bb7Var2);
                            }
                        }
                        final zk4 zk4Var2 = zk4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final ql4 ql4Var3 = ql4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        bm.f3(new Runnable() { // from class: kk4
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:109:0x02d3  */
                            /* JADX WARN: Type inference failed for: r12v12 */
                            /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r12v16 */
                            /* JADX WARN: Type inference failed for: r16v0 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2 */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                String str8;
                                View view;
                                int i13;
                                ?? r12;
                                pk4 pk4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                zk4 zk4Var3 = zk4.this;
                                sk4 sk4Var = zk4Var3.U;
                                xk4 xk4Var = zk4Var3.V;
                                ArrayList arrayList15 = zk4Var3.n;
                                SparseArray sparseArray2 = zk4Var3.h;
                                ArrayList arrayList16 = zk4Var3.e0;
                                HashMap hashMap = zk4Var3.r;
                                ArrayList arrayList17 = zk4Var3.d0;
                                ArrayList arrayList18 = zk4Var3.f;
                                cv cvVar2 = zk4Var3.b;
                                xcb xcbVar2 = zk4Var3.c;
                                if (i12 != zk4Var3.Q) {
                                    return;
                                }
                                zk4Var3.N = false;
                                if (tL_error != null) {
                                    lza lzaVar = xcbVar2.d;
                                    gd6 gd6Var = xcbVar2.e;
                                    lzaVar.setText(ii6.M0(2131745440, null));
                                    gd6Var.setVisibility(0);
                                    gd6Var.setText(ii6.M0(2131745447, null));
                                    xcbVar2.e(false, true);
                                    return;
                                }
                                xcbVar2.e(false, true);
                                lza lzaVar2 = xcbVar2.d;
                                gd6 gd6Var2 = xcbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                zk4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                am7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                mj7.s1(i14).k4(messages_messages2.users, false);
                                mj7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                zk4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                zk4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    bb7 bb7Var3 = (bb7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = bb7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(bb7Var3);
                                    arrayList18.add(bb7Var3);
                                    sparseArray2.put(bb7Var3.f1(), bb7Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = zk4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(bb7Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(bb7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, bb7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(bb7Var3.f1(), bb7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            r02.O5[r16] = arrayList22.size() == r02.I5 ? true : r16;
                                            r02.M1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i15 = i16 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > zk4Var3.P) {
                                    zk4Var3.P = arrayList18.size();
                                }
                                zk4Var3.O = arrayList18.size() >= zk4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                ql4 ql4Var4 = ql4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (ql4Var4 != null) {
                                    if (TextUtils.isEmpty(zk4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            lzaVar2.setText(ii6.M0(2131745441, null));
                                            byte b2 = ql4Var4.d;
                                            String M0 = b2 == 1 ? ii6.M0(2131745446, null) : b2 == 0 ? ii6.M0(2131745444, null) : b2 == 2 ? ii6.M0(2131745445, null) : b2 == 3 ? ii6.M0(2131745443, null) : ii6.M0(2131745442, null);
                                            gd6Var2.setVisibility(0);
                                            gd6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    lzaVar2.setText(ii6.M0(2131745440, null));
                                    gd6Var2.setVisibility(0);
                                    gd6Var2.setText(ii6.M0(2131745447, null));
                                } else {
                                    str8 = str9;
                                    lzaVar2.setText(ii6.M0(2131745440, null));
                                    gd6Var2.setVisibility(8);
                                }
                                if (ql4Var4 != null) {
                                    byte b3 = ql4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            zk4Var3.d = zk4Var3.W;
                                        } else if (b3 == 2) {
                                            zk4Var3.d = zk4Var3.a0;
                                        } else if (b3 == 3) {
                                            zk4Var3.d = zk4Var3.b0;
                                        } else if (b3 == 5) {
                                            zk4Var3.d = zk4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(zk4Var3.R)) {
                                        zk4Var3.d = xk4Var;
                                    } else {
                                        zk4Var3.d = sk4Var;
                                    }
                                } else {
                                    zk4Var3.d = sk4Var;
                                }
                                jg9 adapter = cvVar2.getAdapter();
                                dg9 dg9Var3 = zk4Var3.d;
                                if (adapter != dg9Var3) {
                                    cvVar2.setAdapter(dg9Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i13 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str8 != null && str8.length() >= 3 && (ii6.M0(2131745541, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || glc.h(glc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, glc.h(glc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        zk4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (ii6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                zk4Var3.f0 = true;
                                            }
                                        }
                                        pk4Var2 = zk4Var3.i0;
                                        i13 = r12;
                                        if (pk4Var2 != null) {
                                            ((tj3) pk4Var2).i(TextUtils.isEmpty(zk4Var3.R), arrayList17, arrayList16, zk4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    zk4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    pk4Var2 = zk4Var3.i0;
                                    i13 = r12;
                                    if (pk4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cvVar2.getChildAt(i20);
                                    if (childAt instanceof ro4) {
                                        i19 = RecyclerView.T(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cvVar2.removeView(view2);
                                }
                                if ((zk4Var3.l0.getVisibility() == 0 && cvVar2.getChildCount() == 0) || (cvVar2.getAdapter() != xk4Var && view2 != null)) {
                                    zk4Var3.getViewTreeObserver().addOnPreDrawListener(new e52(zk4Var3, (ro4) view2, i19, b));
                                }
                                zk4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        mk4 mk4Var = this.l0;
        if (ql4Var == null) {
            mk4Var.setViewType(1);
            return;
        }
        byte b = ql4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                mk4Var.setViewType(2);
                return;
            } else {
                mk4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            mk4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            mk4Var.setViewType(4);
        } else if (b == 2) {
            mk4Var.setViewType(5);
        }
    }

    public final void i(pk4 pk4Var, boolean z) {
        this.i0 = pk4Var;
        if (!z || pk4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((tj3) pk4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.x1(0, i, 0, i2);
        } else {
            cvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = glc.t0;
        this.r0 = i;
        sv7.f(i).b(this, sv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.r0).n(this, sv7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dg9 dg9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (dg9Var = this.d) == this.V) {
            this.s0 = true;
            dg9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        xm0 xm0Var = new xm0(null);
        xm0Var.e = new g10((byte) 17);
        xm0Var.d(385875968, 402653183);
        xm0Var.c(385875968, 402653183);
        xm0Var.b(0, 0);
        xm0Var.f = 1.0f;
        xm0Var.h = 1.0f;
        qk4 qk4Var = this.n0;
        rm0 c = tm0Var.c(qk4Var, xm0Var, false);
        qk4Var.b = c;
        c.s(bm.M(11.5f));
        qk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(g6a g6aVar) {
        this.j0 = g6aVar;
    }

    public void setUiCallback(yk4 yk4Var) {
        this.p0 = yk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // xxb
    public final void updateColors() {
        try {
            qk4 qk4Var = this.n0;
            if (qk4Var != null) {
                qk4Var.updateColors();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
