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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vk4 extends FrameLayout implements h0c, tw7, nb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ml4 E;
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
    public final nk4 T;
    public final ok4 U;
    public final tk4 V;
    public final qk4 W;
    public final mn0 a;
    public final sk4 a0;
    public final cv b;
    public final qk4 b0;
    public final teb c;
    public final qk4 c0;
    public ai9 d;
    public final ArrayList d0;
    public ek4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final gx3 g0;
    public final SparseArray h;
    public final hk4 h0;
    public lk4 i0;
    public e8a j0;
    public final cc6 k0;
    public final ik4 l0;
    public final qo m0;
    public final ArrayList n;
    public final mk4 n0;
    public final nz3 o0;
    public uk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public vk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new mn0(0, this, a73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new nk4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new gx3(this, (byte) 5);
        this.h0 = new hk4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new nz3((Object) this, (byte) 24);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        r1c.h(p0c.X5, null, this);
        cv cvVar = new cv((byte) 19, (Context) parentActivity, (Object) this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new zd3(this));
        cc6 cc6Var = new cc6();
        this.k0 = cc6Var;
        cvVar.setLayoutManager(cc6Var);
        ik4 ik4Var = new ik4((byte) 0, parentActivity, this);
        this.l0 = ik4Var;
        addView(ik4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new jk4(this));
        mk4 mk4Var = new mk4(parentActivity);
        this.n0 = mk4Var;
        String u = wi6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(mk4Var.c, u)) {
            mk4Var.c = u;
            mk4Var.a.t(u, true, true);
        }
        addView(mk4Var, o6f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new ok4(this);
        this.V = new tk4(this, getContext());
        this.W = new qk4(this, getContext(), 1);
        this.a0 = new sk4(this, getContext());
        this.b0 = new qk4(this, getContext(), 4);
        this.c0 = new qk4(this, getContext(), 2);
        teb tebVar = new teb(parentActivity, ik4Var, 1, null);
        this.c = tebVar;
        addView(tebVar);
        cvVar.setEmptyView(tebVar);
        tebVar.setVisibility(8);
        a();
    }

    public static CharSequence b(fc7 fc7Var, boolean z) {
        return c(fc7Var, z, 0, null);
    }

    public static CharSequence c(fc7 fc7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return "";
        }
        if (fc7.k4(message)) {
            ac9 c = bc9.f(fc7Var.K1).c(fc7.M1(fc7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (fc7Var.A4()) {
            return fc7Var.b1 ? wi6.M0(2131744739, null) : fc7Var.U0 ? wi6.M0(2131744740, null) : wi6.M0(2131744741, null);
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
            gp2 gp2Var = new gp2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                gp2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = fc7Var.k;
        if (message2.saved_peer_id != null) {
            if (fc7Var.T1() >= 0) {
                user = pk7.u1(znc.t0).Z1(Long.valueOf(fc7Var.T1()));
                M0 = null;
            } else if (fc7Var.T1() < 0) {
                M0 = pk7.u1(znc.t0).M0(Long.valueOf(-fc7Var.T1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User Z1 = message2.from_id.user_id != 0 ? pk7.u1(znc.t0).Z1(Long.valueOf(fc7Var.k.from_id.user_id)) : null;
            M0 = fc7Var.k.from_id.chat_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = fc7Var.k.from_id.channel_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.channel_id)) : null;
            }
            M02 = fc7Var.k.peer_id.channel_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = fc7Var.k.peer_id.chat_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.chat_id)) : null;
            }
            if (!bf2.V(M02) && !z) {
                M02 = null;
            }
            user = Z1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (bf2.c0(M02) && (g2 = pk7.u1(znc.t0).j4.g(M02.id, fc7.f2(fc7Var.K1, fc7Var.k, true, false))) != null) {
                    charSequence2 = ps4.j(g2, null, null);
                }
                CharSequence m = sy3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(sy3.m(moc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = sy3.m(moc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (bf2.c0(M0) && (g = pk7.u1(znc.t0).j4.g(M0.id, fc7.f2(fc7Var.K1, fc7Var.k, true, false))) != null) {
                charSequence3 = ps4.j(g, null, null);
            }
            charSequence = sy3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        mk4 mk4Var = this.n0;
        mk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        mk4Var.setAlpha(f);
        mk4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.e7));
        hashSet.add(Integer.valueOf(p0c.N8));
        hashSet.add(Integer.valueOf(p0c.W8));
        hashSet.add(Integer.valueOf(p0c.X8));
        hashSet.add(Integer.valueOf(p0c.w9));
        hashSet.add(Integer.valueOf(p0c.v9));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.u9));
        hashSet.add(Integer.valueOf(p0c.s9));
        hashSet.add(Integer.valueOf(p0c.r9));
        hashSet.add(Integer.valueOf(p0c.q9));
        hashSet.add(Integer.valueOf(p0c.p9));
        hashSet.add(Integer.valueOf(p0c.o9));
        hashSet.add(Integer.valueOf(p0c.n9));
        hashSet.add(Integer.valueOf(p0c.m9));
        hashSet.add(Integer.valueOf(p0c.k9));
        hashSet.add(Integer.valueOf(p0c.j9));
        hashSet.add(Integer.valueOf(p0c.d9));
        hashSet.add(Integer.valueOf(p0c.g9));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.c9));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.V8));
        hashSet.add(Integer.valueOf(p0c.U8));
        hashSet.add(Integer.valueOf(p0c.Q8));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.O8));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.si));
        hashSet.add(Integer.valueOf(p0c.ti));
        hashSet.add(Integer.valueOf(p0c.E6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.kj));
        hashSet.add(Integer.valueOf(p0c.ri));
        hashSet.add(Integer.valueOf(p0c.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (bf2.S(znc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        ai9 ai9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList2.get(i2);
            TLRPC.Message message = fc7Var.k;
            String str = fc7Var.Y;
            long E0 = fc7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (fc7Var.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(fc7Var.i1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(fc7Var);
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
        if (!z || (ai9Var = this.d) == null) {
            return;
        }
        ai9Var.f();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof ii3) {
                    ((ii3) cvVar.getChildAt(i3)).h0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, fc7 fc7Var, int i2) {
        String str;
        if (fc7Var != null) {
            if (this.p0.m()) {
                this.p0.f(fc7Var, view, i2);
                return;
            }
            if (view instanceof ii3) {
                this.p0.h(fc7Var);
                return;
            }
            byte b = this.E.d;
            hk4 hk4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, hk4Var);
                this.S = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof fqa) {
                    ((fqa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof jqa) {
                    jqa jqaVar = (jqa) view;
                    TLRPC.Document I0 = fc7Var.I0();
                    if (!jqaVar.H) {
                        if (jqaVar.G) {
                            uf4.I(k5.a(znc.t0).a).g(I0);
                            jqaVar.f(true);
                            return;
                        } else {
                            fc7 message = jqaVar.getMessage();
                            message.P = true;
                            uf4.I(k5.a(znc.t0).a).a0(I0, message, 0, 0);
                            jqaVar.f(true);
                            return;
                        }
                    }
                    if (!fc7Var.x()) {
                        bm.u2(fc7Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(fc7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, hk4Var);
                        this.S = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList t = ho4.t(fc7Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, hk4Var);
                        this.S = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = fc7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var) == null) {
                                eVar.createArticleViewer(false).L(fc7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            ly3.E0(this.M, fc7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((mqa) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    public final void f(fc7 fc7Var, View view, int i) {
        if (!this.p0.m()) {
            this.p0.c();
        }
        if (this.p0.m()) {
            this.p0.f(fc7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.H3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            s11.u(this.L, str);
        }
    }

    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        arrayList.add(new t1c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        int i = p0c.c7;
        cv cvVar = this.b;
        arrayList.add(new t1c(cvVar, TLObject.FLAG_13, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.e7;
        arrayList.add(new t1c(cvVar, TLObject.FLAG_14, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(cvVar, 8, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.ij));
        arrayList.add(new t1c(cvVar, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(cvVar, TLObject.FLAG_13, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(cvVar, TLObject.FLAG_14, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(cvVar, TLObject.FLAG_13, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(cvVar, TLObject.FLAG_14, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        teb tebVar = this.c;
        arrayList.add(new t1c(tebVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(tebVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [ek4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final ml4 ml4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (ml4Var == null ? (byte) -1 : ml4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = ml4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ek4 ek4Var = this.e;
        if (ek4Var != null) {
            bm.r(ek4Var);
        }
        gx3 gx3Var = this.g0;
        bm.r(gx3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        teb tebVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (ml4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            tebVar.setVisibility(0);
            ai9 ai9Var = this.d;
            if (ai9Var != null) {
                ai9Var.f();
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
        ai9 ai9Var2 = this.d;
        if (ai9Var2 != null) {
            ai9Var2.f();
        }
        if (!z5) {
            gx3Var.run();
            tebVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            lk4 lk4Var = this.i0;
            if (lk4Var != null) {
                ((sj3) lk4Var).h(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = znc.t0;
        ?? r0 = new Runnable() { // from class: ek4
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
                final vk4 vk4Var = vk4.this;
                ArrayList arrayList5 = vk4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final ml4 ml4Var2 = ml4Var;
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
                        en7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i5;
                    tLMethod_messages_searchGlobal2.q = str5;
                    tLMethod_messages_searchGlobal2.filter = ml4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ml4Var2.e;
                    tLMethod_messages_searchGlobal2.community = pk7.u1(i3).h1(j8);
                    if (j6 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(vk4Var.x) && !arrayList5.isEmpty()) {
                        fc7 fc7Var = (fc7) o40.h(i6, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fc7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = vk4Var.w;
                        tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(fc7.F1(fc7Var.k.peer_id));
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
                    tLMethod_messages_search.filter = ml4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ml4Var2.e;
                    tLMethod_messages_search.peer = pk7.u1(k5.a(i7).a).l1(j7);
                    if (j9 > 0) {
                        tLMethod_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tLMethod_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(vk4Var.x) && !arrayList5.isEmpty()) {
                            tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList5)).i1();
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
                vk4Var.x = str5;
                vk4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                ol4.J1(vk4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new vpc() { // from class: fk4
                    @Override // vpc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                fc7 fc7Var2 = new fc7(i10, messages_messages.messages.get(i11), false, true);
                                fc7Var2.W5(str7, true);
                                arrayList10.add(fc7Var2);
                            }
                        }
                        final vk4 vk4Var2 = vk4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final ml4 ml4Var3 = ml4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        bm.g3(new Runnable() { // from class: gk4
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
                                lk4 lk4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                vk4 vk4Var3 = vk4.this;
                                ok4 ok4Var = vk4Var3.U;
                                tk4 tk4Var = vk4Var3.V;
                                ArrayList arrayList15 = vk4Var3.n;
                                SparseArray sparseArray2 = vk4Var3.h;
                                ArrayList arrayList16 = vk4Var3.e0;
                                HashMap hashMap = vk4Var3.r;
                                ArrayList arrayList17 = vk4Var3.d0;
                                ArrayList arrayList18 = vk4Var3.f;
                                cv cvVar2 = vk4Var3.b;
                                teb tebVar2 = vk4Var3.c;
                                if (i12 != vk4Var3.Q) {
                                    return;
                                }
                                vk4Var3.N = false;
                                if (tL_error != null) {
                                    j1b j1bVar = tebVar2.d;
                                    ud6 ud6Var = tebVar2.e;
                                    j1bVar.setText(wi6.M0(2131745390, null));
                                    ud6Var.setVisibility(0);
                                    ud6Var.setText(wi6.M0(2131745397, null));
                                    tebVar2.e(false, true);
                                    return;
                                }
                                tebVar2.e(false, true);
                                j1b j1bVar2 = tebVar2.d;
                                ud6 ud6Var2 = tebVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                vk4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                en7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                pk7.u1(i14).m4(messages_messages2.users, false);
                                pk7.u1(i14).f4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                vk4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                vk4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    fc7 fc7Var3 = (fc7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = fc7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(fc7Var3);
                                    arrayList18.add(fc7Var3);
                                    sparseArray2.put(fc7Var3.i1(), fc7Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i17 = vk4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.Y6;
                                        if (i17 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(fc7Var3.i1()) < 0) {
                                                if (s0.P5) {
                                                    arrayList22.add(fc7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, fc7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(fc7Var3.i1(), fc7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            s0.O5[r16] = arrayList22.size() == s0.I5 ? true : r16;
                                            s0.N1();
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
                                if (arrayList18.size() > vk4Var3.P) {
                                    vk4Var3.P = arrayList18.size();
                                }
                                vk4Var3.O = arrayList18.size() >= vk4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                ml4 ml4Var4 = ml4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (ml4Var4 != null) {
                                    if (TextUtils.isEmpty(vk4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            j1bVar2.setText(wi6.M0(2131745391, null));
                                            byte b2 = ml4Var4.d;
                                            String M0 = b2 == 1 ? wi6.M0(2131745396, null) : b2 == 0 ? wi6.M0(2131745394, null) : b2 == 2 ? wi6.M0(2131745395, null) : b2 == 3 ? wi6.M0(2131745393, null) : wi6.M0(2131745392, null);
                                            ud6Var2.setVisibility(0);
                                            ud6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    j1bVar2.setText(wi6.M0(2131745390, null));
                                    ud6Var2.setVisibility(0);
                                    ud6Var2.setText(wi6.M0(2131745397, null));
                                } else {
                                    str8 = str9;
                                    j1bVar2.setText(wi6.M0(2131745390, null));
                                    ud6Var2.setVisibility(8);
                                }
                                if (ml4Var4 != null) {
                                    byte b3 = ml4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            vk4Var3.d = vk4Var3.W;
                                        } else if (b3 == 2) {
                                            vk4Var3.d = vk4Var3.a0;
                                        } else if (b3 == 3) {
                                            vk4Var3.d = vk4Var3.b0;
                                        } else if (b3 == 5) {
                                            vk4Var3.d = vk4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(vk4Var3.R)) {
                                        vk4Var3.d = tk4Var;
                                    } else {
                                        vk4Var3.d = ok4Var;
                                    }
                                } else {
                                    vk4Var3.d = ok4Var;
                                }
                                gi9 adapter = cvVar2.getAdapter();
                                ai9 ai9Var3 = vk4Var3.d;
                                if (adapter != ai9Var3) {
                                    cvVar2.setAdapter(ai9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (wi6.M0(2131745491, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || znc.h(znc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, znc.h(znc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        vk4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (wi6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                vk4Var3.f0 = true;
                                            }
                                        }
                                        lk4Var2 = vk4Var3.i0;
                                        i13 = r12;
                                        if (lk4Var2 != null) {
                                            ((sj3) lk4Var2).h(TextUtils.isEmpty(vk4Var3.R), arrayList17, arrayList16, vk4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    vk4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    lk4Var2 = vk4Var3.i0;
                                    i13 = r12;
                                    if (lk4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cvVar2.getChildAt(i20);
                                    if (childAt instanceof po4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cvVar2.removeView(view2);
                                }
                                if ((vk4Var3.l0.getVisibility() == 0 && cvVar2.getChildCount() == 0) || (cvVar2.getAdapter() != tk4Var && view2 != null)) {
                                    vk4Var3.getViewTreeObserver().addOnPreDrawListener(new y42(vk4Var3, (po4) view2, i19, b));
                                }
                                vk4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        bm.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        ik4 ik4Var = this.l0;
        if (ml4Var == null) {
            ik4Var.setViewType(1);
            return;
        }
        byte b = ml4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                ik4Var.setViewType(2);
                return;
            } else {
                ik4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            ik4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            ik4Var.setViewType(4);
        } else if (b == 2) {
            ik4Var.setViewType(5);
        }
    }

    public final void i(lk4 lk4Var, boolean z) {
        this.i0 = lk4Var;
        if (!z || lk4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((sj3) lk4Var).h(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.y1(0, i, 0, i2);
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
        int i = znc.t0;
        this.r0 = i;
        xw7.f(i).b(this, xw7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.r0).n(this, xw7.q4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ai9 ai9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (ai9Var = this.d) == this.V) {
            this.s0 = true;
            ai9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        vm0 vm0Var = new vm0(null);
        vm0Var.e = new sz((byte) 18);
        vm0Var.f(385875968, 402653183);
        vm0Var.e(385875968, 402653183);
        vm0Var.d(0, 0);
        vm0Var.f = 1.0f;
        vm0Var.h = 1.0f;
        mk4 mk4Var = this.n0;
        qm0 c = sm0Var.c(mk4Var, vm0Var, false);
        mk4Var.b = c;
        c.s(bm.M(11.5f));
        mk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(e8a e8aVar) {
        this.j0 = e8aVar;
    }

    public void setUiCallback(uk4 uk4Var) {
        this.p0 = uk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            mk4 mk4Var = this.n0;
            if (mk4Var != null) {
                mk4Var.updateColors();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
