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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xp4 extends FrameLayout implements e8c, f38, hg4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public nq4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final op4 W;
    public final fp0 a;
    public final pp4 a0;
    public final ew b;
    public final vp4 b0;
    public final omb c;
    public final rp4 c0;
    public to9 d;
    public final tp4 d0;
    public fp4 e;
    public final rp4 e0;
    public final ArrayList f;
    public final rp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final z04 j0;
    public final ip4 k0;
    public mp4 l0;
    public ofa m0;
    public final ArrayList n;
    public final di6 n0;
    public final jp4 o0;
    public final rp p0;
    public final np4 q0;
    public final HashMap r;
    public final dp4 r0;
    public byte s;
    public wp4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public xp4(e eVar) {
        super(eVar.getParentActivity());
        byte b = 0;
        this.a = new fp0(0, this, m93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new op4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new z04(this, (byte) 5);
        this.k0 = new ip4(this);
        this.p0 = new rp((int[]) null);
        this.r0 = new dp4(this, b);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        n9c.h(l8c.X5, null, this);
        ew ewVar = new ew((byte) 19, (Context) parentActivity, (Object) this);
        this.b = ewVar;
        ewVar.setOnItemClickListener(new ep4(this, b));
        ewVar.setOnItemLongClickListener(new ei3(this));
        di6 di6Var = new di6();
        this.n0 = di6Var;
        ewVar.setLayoutManager(di6Var);
        jp4 jp4Var = new jp4((byte) 0, parentActivity, this);
        this.o0 = jp4Var;
        addView(jp4Var);
        addView(ewVar);
        ewVar.setSectionsType(2);
        ewVar.setSkipDrawSection(true);
        ewVar.setOnScrollListener(new kp4(this));
        np4 np4Var = new np4(parentActivity);
        this.q0 = np4Var;
        String u = xo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(np4Var.c, u)) {
            np4Var.c = u;
            np4Var.a.t(u, true, true);
        }
        addView(np4Var, mgf.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new pp4(this);
        this.b0 = new vp4(this, getContext());
        this.c0 = new rp4(this, getContext(), 1);
        this.d0 = new tp4(this, getContext());
        this.e0 = new rp4(this, getContext(), 4);
        this.f0 = new rp4(this, getContext(), 2);
        omb ombVar = new omb(parentActivity, jp4Var, 1, null);
        this.c = ombVar;
        addView(ombVar);
        ewVar.setEmptyView(ombVar);
        ombVar.setVisibility(8);
        a();
    }

    public static CharSequence b(fi7 fi7Var, boolean z) {
        return c(fi7Var, z, 0, null);
    }

    public static CharSequence c(fi7 fi7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat N0;
        TLRPC.Chat N02;
        TLRPC.User user;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (fi7Var == null || (message = fi7Var.k) == null) {
            return "";
        }
        if (fi7.m4(message)) {
            ui9 c = vi9.f(fi7Var.K1).c(fi7.M1(fi7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (fi7Var.C4()) {
            return fi7Var.b1 ? xo6.M0(2131744708, null) : fi7Var.U0 ? xo6.M0(2131744709, null) : xo6.M0(2131744710, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = w0;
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
            pr2 pr2Var = new pr2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                pr2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = fi7Var.k;
        if (message2.saved_peer_id != null) {
            if (fi7Var.W1() >= 0) {
                user = pq7.v1(hwc.w0).a2(Long.valueOf(fi7Var.W1()));
                N0 = null;
            } else if (fi7Var.W1() < 0) {
                N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-fi7Var.W1()));
                user = null;
                N02 = null;
            } else {
                user = null;
                N0 = null;
            }
            N02 = N0;
        } else {
            TLRPC.User a2 = message2.from_id.user_id != 0 ? pq7.v1(hwc.w0).a2(Long.valueOf(fi7Var.k.from_id.user_id)) : null;
            N0 = fi7Var.k.from_id.chat_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.chat_id)) : null;
            if (N0 == null) {
                N0 = fi7Var.k.from_id.channel_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.channel_id)) : null;
            }
            N02 = fi7Var.k.peer_id.channel_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.channel_id)) : null;
            if (N02 == null) {
                N02 = fi7Var.k.peer_id.chat_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.chat_id)) : null;
            }
            if (!hh2.V(N02) && !z) {
                N02 = null;
            }
            user = a2;
        }
        if (user != null) {
            if (N02 != null) {
                CharSequence charSequence2 = N02.title;
                if (hh2.c0(N02) && (g2 = pq7.v1(hwc.w0).m4.g(N02.id, fi7.i2(fi7Var.K1, fi7Var.k, true, false))) != null) {
                    charSequence2 = px4.j(g2, null, null);
                }
                CharSequence m = u24.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(u24.m(uwc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = u24.m(uwc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (N0 != null) {
            CharSequence charSequence3 = N0.title;
            if (hh2.c0(N0) && (g = pq7.v1(hwc.w0).m4.g(N0.id, fi7.i2(fi7Var.K1, fi7Var.k, true, false))) != null) {
                charSequence3 = px4.j(g, null, null);
            }
            charSequence = u24.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        np4 np4Var = this.q0;
        np4Var.setTranslationY((1.0f - f) * (-cn.M(24.0f)));
        np4Var.setAlpha(f);
        np4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.w9));
        hashSet.add(Integer.valueOf(l8c.v9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.s9));
        hashSet.add(Integer.valueOf(l8c.r9));
        hashSet.add(Integer.valueOf(l8c.q9));
        hashSet.add(Integer.valueOf(l8c.p9));
        hashSet.add(Integer.valueOf(l8c.o9));
        hashSet.add(Integer.valueOf(l8c.n9));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.k9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.V8));
        hashSet.add(Integer.valueOf(l8c.U8));
        hashSet.add(Integer.valueOf(l8c.Q8));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.si));
        hashSet.add(Integer.valueOf(l8c.ti));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.kj));
        hashSet.add(Integer.valueOf(l8c.ri));
        hashSet.add(Integer.valueOf(l8c.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (hh2.S(hwc.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        to9 to9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList2.get(i2);
            TLRPC.Message message = fi7Var.k;
            String str = fi7Var.Y;
            long E0 = fi7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (fi7Var.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(fi7Var.i1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(fi7Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.S--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (to9Var = this.d) == null) {
            return;
        }
        to9Var.f();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            ew ewVar = this.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ewVar.getChildAt(i3) instanceof cm3) {
                    ((cm3) ewVar.getChildAt(i3)).g0(0, true);
                }
                ewVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, fi7 fi7Var, int i2) {
        String str;
        if (fi7Var != null) {
            if (this.s0.r()) {
                this.s0.g(fi7Var, view, i2);
                return;
            }
            if (view instanceof cm3) {
                this.s0.k(fi7Var);
                return;
            }
            byte b = this.H.d;
            ip4 ip4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.r0().U1(null, eVar, null);
                PhotoViewer.r0().o1(arrayList, i, 0L, 0L, 0L, ip4Var);
                this.V = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof wxa) {
                    ((wxa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof aya) {
                    aya ayaVar = (aya) view;
                    TLRPC.Document I0 = fi7Var.I0();
                    if (!ayaVar.K) {
                        if (ayaVar.J) {
                            ok4.I(k5.a(hwc.w0).a).g(I0);
                            ayaVar.f(true);
                            return;
                        } else {
                            fi7 message = ayaVar.getMessage();
                            message.P = true;
                            ok4.I(k5.a(hwc.w0).a).a0(I0, message, 0, 0);
                            ayaVar.f(true);
                            return;
                        }
                    }
                    if (!fi7Var.x()) {
                        cn.u2(fi7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.r0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(fi7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(arrayList, indexOf, 0L, 0L, 0L, ip4Var);
                        this.V = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList r = yz6.r(fi7Var);
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(r, 0, 0L, 0L, 0L, ip4Var);
                        this.V = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.O1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var) == null) {
                                eVar.createArticleViewer(false).L(fi7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            n24.E0(this.P, fi7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((dya) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    public final void f(fi7 fi7Var, View view, int i) {
        if (!this.s0.r()) {
            this.s0.c();
        }
        if (this.s0.r()) {
            this.s0.g(fi7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cn.H3(str)) {
            el.n0(this.P, str, true, true);
        } else {
            m31.u(this.O, str);
        }
    }

    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        arrayList.add(new p9c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        int i = l8c.c7;
        ew ewVar = this.b;
        arrayList.add(new p9c(ewVar, TLObject.FLAG_13, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.e7;
        arrayList.add(new p9c(ewVar, TLObject.FLAG_14, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(ewVar, 8, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.ij));
        arrayList.add(new p9c(ewVar, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(ewVar, TLObject.FLAG_13, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(ewVar, TLObject.FLAG_14, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(ewVar, TLObject.FLAG_13, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(ewVar, TLObject.FLAG_14, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        omb ombVar = this.c;
        arrayList.add(new p9c(ombVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(ombVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [fp4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final nq4 nq4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (nq4Var == null ? (byte) -1 : nq4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = nq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        fp4 fp4Var = this.e;
        if (fp4Var != null) {
            cn.r(fp4Var);
        }
        z04 z04Var = this.j0;
        cn.r(z04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        omb ombVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (nq4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            ombVar.setVisibility(0);
            to9 to9Var = this.d;
            if (to9Var != null) {
                to9Var.f();
            }
            this.T++;
            ew ewVar = this.b;
            if (ewVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                ewVar.getPinnedHeader().setAlpha(0.0f);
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
        this.Q = true;
        to9 to9Var2 = this.d;
        if (to9Var2 != null) {
            to9Var2.f();
        }
        if (!z5) {
            z04Var.run();
            ombVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            mp4 mp4Var = this.l0;
            if (mp4Var != null) {
                ((mn3) mp4Var).h(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = hwc.w0;
        ?? r0 = new Runnable() { // from class: fp4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                final xp4 xp4Var = xp4.this;
                ArrayList arrayList5 = xp4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final nq4 nq4Var2 = nq4Var;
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
                        et7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i5;
                    tLMethod_messages_searchGlobal2.q = str5;
                    tLMethod_messages_searchGlobal2.filter = nq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : nq4Var2.e;
                    tLMethod_messages_searchGlobal2.community = pq7.v1(i3).i1(j8);
                    if (j6 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(xp4Var.x) && !arrayList5.isEmpty()) {
                        fi7 fi7Var = (fi7) y50.g(i6, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fi7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = xp4Var.w;
                        tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(fi7.F1(fi7Var.k.peer_id));
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    tLMethod_messages_searchGlobal2.flags |= i6;
                    tLMethod_messages_searchGlobal2.folder_id = i4;
                    tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                } else {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str5;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = nq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : nq4Var2.e;
                    tLMethod_messages_search.peer = pq7.v1(k5.a(i7).a).m1(j7);
                    if (j9 > 0) {
                        tLMethod_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tLMethod_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(xp4Var.x) && !arrayList5.isEmpty()) {
                            tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList5)).i1();
                            i3 = i7;
                            j6 = j9;
                            tLMethod_messages_searchGlobal = tLMethod_messages_search;
                        }
                    } else {
                        str5 = str5;
                    }
                    tLMethod_messages_search.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    tLMethod_messages_searchGlobal = tLMethod_messages_search;
                }
                final ArrayList arrayList8 = arrayList6;
                xp4Var.x = str5;
                xp4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                pq4.J1(xp4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new dyc() { // from class: gp4
                    @Override // dyc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                fi7 fi7Var2 = new fi7(i10, messages_messages.messages.get(i11), false, true);
                                fi7Var2.Y5(str7, true);
                                arrayList10.add(fi7Var2);
                            }
                        }
                        final xp4 xp4Var2 = xp4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final nq4 nq4Var3 = nq4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        cn.g3(new Runnable() { // from class: hp4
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
                                mp4 mp4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                xp4 xp4Var3 = xp4.this;
                                pp4 pp4Var = xp4Var3.a0;
                                vp4 vp4Var = xp4Var3.b0;
                                ArrayList arrayList15 = xp4Var3.n;
                                SparseArray sparseArray2 = xp4Var3.h;
                                ArrayList arrayList16 = xp4Var3.h0;
                                HashMap hashMap = xp4Var3.r;
                                ArrayList arrayList17 = xp4Var3.g0;
                                ArrayList arrayList18 = xp4Var3.f;
                                ew ewVar2 = xp4Var3.b;
                                omb ombVar2 = xp4Var3.c;
                                if (i12 != xp4Var3.T) {
                                    return;
                                }
                                xp4Var3.Q = false;
                                if (tL_error != null) {
                                    e9b e9bVar = ombVar2.d;
                                    vj6 vj6Var = ombVar2.e;
                                    e9bVar.setText(xo6.M0(2131745359, null));
                                    vj6Var.setVisibility(0);
                                    vj6Var.setText(xo6.M0(2131745366, null));
                                    ombVar2.e(false, true);
                                    return;
                                }
                                ombVar2.e(false, true);
                                e9b e9bVar2 = ombVar2.d;
                                vj6 vj6Var2 = ombVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                xp4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                et7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                pq7.v1(i14).o4(messages_messages2.users, false);
                                pq7.v1(i14).h4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                xp4Var3.S = messages_messages2.count;
                                String str9 = str7;
                                xp4Var3.U = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    fi7 fi7Var3 = (fi7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = fi7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(fi7Var3);
                                    arrayList18.add(fi7Var3);
                                    sparseArray2.put(fi7Var3.i1(), fi7Var3);
                                    if (PhotoViewer.r0().W0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = xp4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.b7;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(fi7Var3.i1()) < 0) {
                                                if (r02.S5) {
                                                    arrayList22.add(fi7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, fi7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(fi7Var3.i1(), fi7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            r02.R5[r16] = arrayList22.size() == r02.L5 ? true : r16;
                                            r02.N1();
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
                                if (arrayList18.size() > xp4Var3.S) {
                                    xp4Var3.S = arrayList18.size();
                                }
                                xp4Var3.R = arrayList18.size() >= xp4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                nq4 nq4Var4 = nq4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (nq4Var4 != null) {
                                    if (TextUtils.isEmpty(xp4Var3.U)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            e9bVar2.setText(xo6.M0(2131745360, null));
                                            byte b2 = nq4Var4.d;
                                            String M0 = b2 == 1 ? xo6.M0(2131745365, null) : b2 == 0 ? xo6.M0(2131745363, null) : b2 == 2 ? xo6.M0(2131745364, null) : b2 == 3 ? xo6.M0(2131745362, null) : xo6.M0(2131745361, null);
                                            vj6Var2.setVisibility(0);
                                            vj6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    e9bVar2.setText(xo6.M0(2131745359, null));
                                    vj6Var2.setVisibility(0);
                                    vj6Var2.setText(xo6.M0(2131745366, null));
                                } else {
                                    str8 = str9;
                                    e9bVar2.setText(xo6.M0(2131745359, null));
                                    vj6Var2.setVisibility(8);
                                }
                                if (nq4Var4 != null) {
                                    byte b3 = nq4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            xp4Var3.d = xp4Var3.c0;
                                        } else if (b3 == 2) {
                                            xp4Var3.d = xp4Var3.d0;
                                        } else if (b3 == 3) {
                                            xp4Var3.d = xp4Var3.e0;
                                        } else if (b3 == 5) {
                                            xp4Var3.d = xp4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(xp4Var3.U)) {
                                        xp4Var3.d = vp4Var;
                                    } else {
                                        xp4Var3.d = pp4Var;
                                    }
                                } else {
                                    xp4Var3.d = pp4Var;
                                }
                                zo9 adapter = ewVar2.getAdapter();
                                to9 to9Var3 = xp4Var3.d;
                                if (adapter != to9Var3) {
                                    ewVar2.setAdapter(to9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (xo6.M0(2131745460, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || hwc.h(hwc.w0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, hwc.h(hwc.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        xp4Var3.i0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (xo6.M0(2131754103, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                xp4Var3.i0 = true;
                                            }
                                        }
                                        mp4Var2 = xp4Var3.l0;
                                        i13 = r12;
                                        if (mp4Var2 != null) {
                                            ((mn3) mp4Var2).h(TextUtils.isEmpty(xp4Var3.U), arrayList17, arrayList16, xp4Var3.i0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    xp4Var3.i0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    mp4Var2 = xp4Var3.l0;
                                    i13 = r12;
                                    if (mp4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = ewVar2.getChildAt(i20);
                                    if (childAt instanceof pt4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    ewVar2.removeView(view2);
                                }
                                if ((xp4Var3.o0.getVisibility() == 0 && ewVar2.getChildCount() == 0) || (ewVar2.getAdapter() != vp4Var && view2 != null)) {
                                    xp4Var3.getViewTreeObserver().addOnPreDrawListener(new d72(xp4Var3, (pt4) view2, i19, b));
                                }
                                xp4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        cn.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        jp4 jp4Var = this.o0;
        if (nq4Var == null) {
            jp4Var.setViewType(1);
            return;
        }
        byte b = nq4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                jp4Var.setViewType(2);
                return;
            } else {
                jp4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            jp4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            jp4Var.setViewType(4);
        } else if (b == 2) {
            jp4Var.setViewType(5);
        }
    }

    public final void i(mp4 mp4Var, boolean z) {
        this.l0 = mp4Var;
        if (!z || mp4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((mn3) mp4Var).h(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ew ewVar = this.b;
        if (z) {
            ewVar.y1(0, i, 0, i2);
        } else {
            ewVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = hwc.w0;
        this.u0 = i;
        j38.f(i).b(this, j38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.u0).n(this, j38.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        to9 to9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cn.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (to9Var = this.d) == this.b0) {
            this.v0 = true;
            to9Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(ko0 ko0Var) {
        no0 no0Var = new no0(null);
        no0Var.e = new a00((byte) 20);
        no0Var.f(385875968, 402653183);
        no0Var.e(385875968, 402653183);
        no0Var.d(0, 0);
        no0Var.f = 1.0f;
        no0Var.h = 1.0f;
        np4 np4Var = this.q0;
        io0 c = ko0Var.c(np4Var, no0Var, false);
        np4Var.b = c;
        c.s(cn.M(11.5f));
        np4Var.b.r(cn.M(5.0f));
    }

    public void setChatPreviewDelegate(ofa ofaVar) {
        this.m0 = ofaVar;
    }

    public void setUiCallback(wp4 wp4Var) {
        this.s0 = wp4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // e8c
    public final void updateColors() {
        try {
            np4 np4Var = this.q0;
            if (np4Var != null) {
                np4Var.updateColors();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
