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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vh4 extends FrameLayout implements hqb, ap7, b94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public mi4 E;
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
    public final nh4 T;
    public final oh4 U;
    public final th4 V;
    public final qh4 W;
    public final fm0 a;
    public final sh4 a0;
    public final fu b;
    public final qh4 b0;
    public final o5b c;
    public final qh4 c0;
    public k99 d;
    public final ArrayList d0;
    public eh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final i04 g0;
    public final SparseArray h;
    public final hh4 h0;
    public lh4 i0;
    public vz9 j0;
    public final a66 k0;
    public final ih4 l0;
    public final on m0;
    public final ArrayList n;
    public final mh4 n0;
    public final uw3 o0;
    public uh4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public vh4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fm0(0, this, t43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new nh4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new i04(this, (byte) 3);
        this.h0 = new hh4(this);
        this.m0 = new on(null);
        this.o0 = new uw3((Object) this, (byte) 23);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        nrb.h(pqb.d6, null, this);
        fu fuVar = new fu((byte) 19, (Context) parentActivity, (Object) this);
        this.b = fuVar;
        byte b = 1;
        fuVar.setOnItemClickListener(new xyc(this, b));
        fuVar.setOnItemLongClickListener(new e44(this, b));
        a66 a66Var = new a66();
        this.k0 = a66Var;
        fuVar.setLayoutManager(a66Var);
        ih4 ih4Var = new ih4((byte) 0, parentActivity, this);
        this.l0 = ih4Var;
        addView(ih4Var);
        addView(fuVar);
        fuVar.setSectionsType(2);
        fuVar.setSkipDrawSection(true);
        fuVar.setOnScrollListener(new jh4(this));
        mh4 mh4Var = new mh4(parentActivity);
        this.n0 = mh4Var;
        String u = sc6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(mh4Var.c, u)) {
            mh4Var.c = u;
            mh4Var.a.t(u, true, true);
        }
        addView(mh4Var, que.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new oh4(this);
        this.V = new th4(this, getContext());
        this.W = new qh4(this, getContext(), 1);
        this.a0 = new sh4(this, getContext());
        this.b0 = new qh4(this, getContext(), 4);
        this.c0 = new qh4(this, getContext(), 2);
        o5b o5bVar = new o5b(parentActivity, ih4Var, 1, null);
        this.c = o5bVar;
        addView(o5bVar);
        fuVar.setEmptyView(o5bVar);
        o5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(y57 y57Var, boolean z) {
        return c(y57Var, z, 0, null);
    }

    public static CharSequence c(y57 y57Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (y57Var == null || (message = y57Var.k) == null) {
            return "";
        }
        if (y57.a4(message)) {
            i39 c = j39.f(y57Var.K1).c(y57.I1(y57Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (y57Var.q4()) {
            return y57Var.b1 ? sc6.M0(2131744907, null) : y57Var.U0 ? sc6.M0(2131744908, null) : sc6.M0(2131744909, null);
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
            fn2 fn2Var = new fn2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                fn2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = y57Var.k;
        if (message2.saved_peer_id != null) {
            if (y57Var.P1() >= 0) {
                user = ce7.s1(pdc.t0).X1(Long.valueOf(y57Var.P1()));
                M0 = null;
            } else if (y57Var.P1() < 0) {
                M0 = ce7.s1(pdc.t0).M0(Long.valueOf(-y57Var.P1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? ce7.s1(pdc.t0).X1(Long.valueOf(y57Var.k.from_id.user_id)) : null;
            M0 = y57Var.k.from_id.chat_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = y57Var.k.from_id.channel_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.channel_id)) : null;
            }
            M02 = y57Var.k.peer_id.channel_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = y57Var.k.peer_id.chat_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.chat_id)) : null;
            }
            if (!fd2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (fd2.c0(M02) && (f2 = ce7.s1(pdc.t0).h4.f(M02.id, y57.b2(y57Var.K1, y57Var.k, true, false))) != null) {
                    charSequence2 = pp4.k(f2, null, null);
                }
                CharSequence m = yv3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(yv3.m(cec.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = yv3.m(cec.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (fd2.c0(M0) && (f = ce7.s1(pdc.t0).h4.f(M0.id, y57.b2(y57Var.K1, y57Var.k, true, false))) != null) {
                charSequence3 = pp4.k(f, null, null);
            }
            charSequence = yv3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        mh4 mh4Var = this.n0;
        mh4Var.setTranslationY((1.0f - f) * (-gl.M(24.0f)));
        mh4Var.setAlpha(f);
        mh4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.T8));
        hashSet.add(Integer.valueOf(pqb.c9));
        hashSet.add(Integer.valueOf(pqb.d9));
        hashSet.add(Integer.valueOf(pqb.C9));
        hashSet.add(Integer.valueOf(pqb.B9));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.y9));
        hashSet.add(Integer.valueOf(pqb.x9));
        hashSet.add(Integer.valueOf(pqb.w9));
        hashSet.add(Integer.valueOf(pqb.v9));
        hashSet.add(Integer.valueOf(pqb.u9));
        hashSet.add(Integer.valueOf(pqb.t9));
        hashSet.add(Integer.valueOf(pqb.s9));
        hashSet.add(Integer.valueOf(pqb.q9));
        hashSet.add(Integer.valueOf(pqb.p9));
        hashSet.add(Integer.valueOf(pqb.j9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.i9));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.b9));
        hashSet.add(Integer.valueOf(pqb.a9));
        hashSet.add(Integer.valueOf(pqb.W8));
        hashSet.add(Integer.valueOf(pqb.V8));
        hashSet.add(Integer.valueOf(pqb.U8));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Ai));
        hashSet.add(Integer.valueOf(pqb.Bi));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.sj));
        hashSet.add(Integer.valueOf(pqb.zi));
        hashSet.add(Integer.valueOf(pqb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (fd2.S(pdc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        k99 k99Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            y57 y57Var = (y57) arrayList2.get(i2);
            TLRPC.Message message = y57Var.k;
            String str = y57Var.Y;
            long B0 = y57.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (y57Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(y57Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(y57Var);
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
        if (!z || (k99Var = this.d) == null) {
            return;
        }
        k99Var.f();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            fu fuVar = this.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fuVar.getChildAt(i3) instanceof xf3) {
                    ((xf3) fuVar.getChildAt(i3)).j0(0, true);
                }
                fuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, y57 y57Var, int i2) {
        String str;
        if (y57Var != null) {
            if (this.p0.u()) {
                this.p0.h(y57Var, view, i2);
                return;
            }
            if (view instanceof xf3) {
                this.p0.r(y57Var);
                return;
            }
            byte b = this.E.d;
            hh4 hh4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.q0().T1(null, eVar, null);
                PhotoViewer.q0().n1(arrayList, i, 0L, 0L, 0L, hh4Var);
                this.S = PhotoViewer.q0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof iha) {
                    ((iha) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof mha) {
                    mha mhaVar = (mha) view;
                    TLRPC.Document F0 = y57Var.F0();
                    if (!mhaVar.H) {
                        if (mhaVar.G) {
                            tc4.H(k5.a(pdc.t0).a).g(F0);
                            mhaVar.f(true);
                            return;
                        } else {
                            y57 message = mhaVar.getMessage();
                            message.P = true;
                            tc4.H(k5.a(pdc.t0).a).Y(F0, message, 0, 0);
                            mhaVar.f(true);
                            return;
                        }
                    }
                    if (!y57Var.x()) {
                        gl.r2(y57Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.q0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(y57Var);
                    if (indexOf >= 0) {
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(arrayList, indexOf, 0L, 0L, 0L, hh4Var);
                        this.S = PhotoViewer.q0().c;
                        return;
                    } else {
                        ArrayList t = me4.t(y57Var);
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(t, 0, 0L, 0L, 0L, hh4Var);
                        this.S = PhotoViewer.q0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = y57Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var) == null) {
                                eVar.createArticleViewer(false).L(y57Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            rv3.J0(this.M, y57Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((pha) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final void f(y57 y57Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(y57Var, view, i);
        }
    }

    public final void g(String str) {
        if (gl.E3(str)) {
            ij.n0(this.M, str, true, true);
        } else {
            n01.u(this.L, str);
        }
    }

    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        arrayList.add(new prb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        int i = pqb.i7;
        fu fuVar = this.b;
        arrayList.add(new prb(fuVar, TLObject.FLAG_13, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.k7;
        arrayList.add(new prb(fuVar, TLObject.FLAG_14, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(fuVar, 8, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.qj));
        arrayList.add(new prb(fuVar, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(fuVar, TLObject.FLAG_13, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(fuVar, TLObject.FLAG_14, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(fuVar, TLObject.FLAG_13, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(fuVar, TLObject.FLAG_14, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        o5b o5bVar = this.c;
        arrayList.add(new prb(o5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(o5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [eh4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final mi4 mi4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (mi4Var == null ? (byte) -1 : mi4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = mi4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        eh4 eh4Var = this.e;
        if (eh4Var != null) {
            gl.r(eh4Var);
        }
        i04 i04Var = this.g0;
        gl.r(i04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        o5b o5bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (mi4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            o5bVar.setVisibility(0);
            k99 k99Var = this.d;
            if (k99Var != null) {
                k99Var.f();
            }
            this.Q++;
            fu fuVar = this.b;
            if (fuVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                fuVar.getPinnedHeader().setAlpha(0.0f);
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
        k99 k99Var2 = this.d;
        if (k99Var2 != null) {
            k99Var2.f();
        }
        if (!z5) {
            i04Var.run();
            o5bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            lh4 lh4Var = this.i0;
            if (lh4Var != null) {
                ((gh3) lh4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = pdc.t0;
        ?? r0 = new Runnable() { // from class: eh4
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
                final vh4 vh4Var = vh4.this;
                ArrayList arrayList5 = vh4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final mi4 mi4Var2 = mi4Var;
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
                        rg7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = mi4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : mi4Var2.e;
                    tL_messages_searchGlobal2.community = ce7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(vh4Var.x) && !arrayList5.isEmpty()) {
                        y57 y57Var = (y57) b00.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = y57Var.e1();
                        tL_messages_searchGlobal2.offset_rate = vh4Var.w;
                        tL_messages_searchGlobal2.offset_peer = ce7.s1(i3).j1(y57.B1(y57Var.k.peer_id));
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
                    tL_messages_search.filter = mi4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : mi4Var2.e;
                    tL_messages_search.peer = ce7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(vh4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((y57) b00.g(1, arrayList5)).e1();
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
                vh4Var.x = str5;
                vh4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                oi4.E1(vh4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new zec() { // from class: fh4
                    @Override // zec
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                y57 y57Var2 = new y57(i10, messages_messages.messages.get(i11), false, true);
                                y57Var2.J5(str7, true);
                                arrayList10.add(y57Var2);
                            }
                        }
                        final vh4 vh4Var2 = vh4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final mi4 mi4Var3 = mi4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        gl.d3(new Runnable() { // from class: gh4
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
                                lh4 lh4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                vh4 vh4Var3 = vh4.this;
                                oh4 oh4Var = vh4Var3.U;
                                th4 th4Var = vh4Var3.V;
                                ArrayList arrayList15 = vh4Var3.n;
                                SparseArray sparseArray2 = vh4Var3.h;
                                ArrayList arrayList16 = vh4Var3.e0;
                                HashMap hashMap = vh4Var3.r;
                                ArrayList arrayList17 = vh4Var3.d0;
                                ArrayList arrayList18 = vh4Var3.f;
                                fu fuVar2 = vh4Var3.b;
                                o5b o5bVar2 = vh4Var3.c;
                                if (i12 != vh4Var3.Q) {
                                    return;
                                }
                                vh4Var3.N = false;
                                if (tL_error != null) {
                                    fsa fsaVar = o5bVar2.d;
                                    s76 s76Var = o5bVar2.e;
                                    fsaVar.setText(sc6.M0(2131745520, null));
                                    s76Var.setVisibility(0);
                                    s76Var.setText(sc6.M0(2131745527, null));
                                    o5bVar2.e(false, true);
                                    return;
                                }
                                o5bVar2.e(false, true);
                                fsa fsaVar2 = o5bVar2.d;
                                s76 s76Var2 = o5bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                vh4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                rg7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                ce7.s1(i14).j4(messages_messages2.users, false);
                                ce7.s1(i14).c4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                vh4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                vh4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    y57 y57Var3 = (y57) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = y57Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(y57Var3);
                                    arrayList18.add(y57Var3);
                                    sparseArray2.put(y57Var3.e1(), y57Var3);
                                    if (PhotoViewer.q0().V0()) {
                                        PhotoViewer q0 = PhotoViewer.q0();
                                        int i17 = vh4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = q0.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = q0.Y6;
                                        if (i17 == q0.c) {
                                            if (sparseArrayArr[0].indexOfKey(y57Var3.e1()) < 0) {
                                                if (q0.P5) {
                                                    arrayList22.add(y57Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, y57Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(y57Var3.e1(), y57Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            q0.O5[r16] = arrayList22.size() == q0.I5 ? true : r16;
                                            q0.M1();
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
                                if (arrayList18.size() > vh4Var3.P) {
                                    vh4Var3.P = arrayList18.size();
                                }
                                vh4Var3.O = arrayList18.size() >= vh4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                mi4 mi4Var4 = mi4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (mi4Var4 != null) {
                                    if (TextUtils.isEmpty(vh4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            fsaVar2.setText(sc6.M0(2131745521, null));
                                            byte b2 = mi4Var4.d;
                                            String M0 = b2 == 1 ? sc6.M0(2131745526, null) : b2 == 0 ? sc6.M0(2131745524, null) : b2 == 2 ? sc6.M0(2131745525, null) : b2 == 3 ? sc6.M0(2131745523, null) : sc6.M0(2131745522, null);
                                            s76Var2.setVisibility(0);
                                            s76Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    fsaVar2.setText(sc6.M0(2131745520, null));
                                    s76Var2.setVisibility(0);
                                    s76Var2.setText(sc6.M0(2131745527, null));
                                } else {
                                    str8 = str9;
                                    fsaVar2.setText(sc6.M0(2131745520, null));
                                    s76Var2.setVisibility(8);
                                }
                                if (mi4Var4 != null) {
                                    byte b3 = mi4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            vh4Var3.d = vh4Var3.W;
                                        } else if (b3 == 2) {
                                            vh4Var3.d = vh4Var3.a0;
                                        } else if (b3 == 3) {
                                            vh4Var3.d = vh4Var3.b0;
                                        } else if (b3 == 5) {
                                            vh4Var3.d = vh4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(vh4Var3.R)) {
                                        vh4Var3.d = th4Var;
                                    } else {
                                        vh4Var3.d = oh4Var;
                                    }
                                } else {
                                    vh4Var3.d = oh4Var;
                                }
                                r99 adapter = fuVar2.getAdapter();
                                k99 k99Var3 = vh4Var3.d;
                                if (adapter != k99Var3) {
                                    fuVar2.setAdapter(k99Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (sc6.M0(2131745621, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || pdc.h(pdc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, pdc.h(pdc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        vh4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (sc6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                vh4Var3.f0 = true;
                                            }
                                        }
                                        lh4Var2 = vh4Var3.i0;
                                        i13 = r12;
                                        if (lh4Var2 != null) {
                                            ((gh3) lh4Var2).i(TextUtils.isEmpty(vh4Var3.R), arrayList17, arrayList16, vh4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    vh4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    lh4Var2 = vh4Var3.i0;
                                    i13 = r12;
                                    if (lh4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = fuVar2.getChildAt(i20);
                                    if (childAt instanceof pl4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    fuVar2.removeView(view2);
                                }
                                if ((vh4Var3.l0.getVisibility() == 0 && fuVar2.getChildCount() == 0) || (fuVar2.getAdapter() != th4Var && view2 != null)) {
                                    vh4Var3.getViewTreeObserver().addOnPreDrawListener(new w32(vh4Var3, (pl4) view2, i19, b));
                                }
                                vh4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        gl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        ih4 ih4Var = this.l0;
        if (mi4Var == null) {
            ih4Var.setViewType(1);
            return;
        }
        byte b = mi4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                ih4Var.setViewType(2);
                return;
            } else {
                ih4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            ih4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            ih4Var.setViewType(4);
        } else if (b == 2) {
            ih4Var.setViewType(5);
        }
    }

    public final void i(lh4 lh4Var, boolean z) {
        this.i0 = lh4Var;
        if (!z || lh4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((gh3) lh4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        fu fuVar = this.b;
        if (z) {
            fuVar.t1(0, i, 0, i2);
        } else {
            fuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = pdc.t0;
        this.r0 = i;
        ep7.f(i).b(this, ep7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.r0).n(this, ep7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        k99 k99Var;
        byte b = this.s;
        byte b2 = 3;
        if (gl.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (k99Var = this.d) == this.V) {
            this.s0 = true;
            k99Var.f();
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

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        ol0 ol0Var = new ol0(null);
        ol0Var.e = new wz((byte) 17);
        ol0Var.f(385875968, 402653183);
        ol0Var.e(385875968, 402653183);
        ol0Var.d(0, 0);
        ol0Var.f = 1.0f;
        ol0Var.h = 1.0f;
        mh4 mh4Var = this.n0;
        jl0 c = ll0Var.c(mh4Var, ol0Var, false);
        mh4Var.b = c;
        c.s(gl.M(11.5f));
        mh4Var.b.r(gl.M(5.0f));
    }

    public void setChatPreviewDelegate(vz9 vz9Var) {
        this.j0 = vz9Var;
    }

    public void setUiCallback(uh4 uh4Var) {
        this.p0 = uh4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // hqb
    public final void updateColors() {
        try {
            mh4 mh4Var = this.n0;
            if (mh4Var != null) {
                mh4Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
