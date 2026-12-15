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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yk4 extends FrameLayout implements vxb, nv7, pb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public pl4 E;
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
    public final qk4 T;
    public final rk4 U;
    public final wk4 V;
    public final tk4 W;
    public final on0 a;
    public final vk4 a0;
    public final cv b;
    public final tk4 b0;
    public final wcb c;
    public final tk4 c0;
    public cg9 d;
    public final ArrayList d0;
    public hk4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final dx3 g0;
    public final SparseArray h;
    public final kk4 h0;
    public ok4 i0;
    public f6a j0;
    public final nb6 k0;
    public final lk4 l0;
    public final qo m0;
    public final ArrayList n;
    public final pk4 n0;
    public final vy3 o0;
    public xk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public yk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new on0(0, this, f73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new qk4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new dx3(this, (byte) 5);
        this.h0 = new kk4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new vy3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        ezb.h(cyb.X5, null, this);
        cv cvVar = new cv((byte) 20, (Context) parentActivity, (Object) this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new v64(this));
        nb6 nb6Var = new nb6();
        this.k0 = nb6Var;
        cvVar.setLayoutManager(nb6Var);
        lk4 lk4Var = new lk4((byte) 0, parentActivity, this);
        this.l0 = lk4Var;
        addView(lk4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new mk4(this));
        pk4 pk4Var = new pk4(parentActivity);
        this.n0 = pk4Var;
        String u = hi6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(pk4Var.c, u)) {
            pk4Var.c = u;
            pk4Var.a.t(u, true, true);
        }
        addView(pk4Var, h3f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new rk4(this);
        this.V = new wk4(this, getContext());
        this.W = new tk4(this, getContext(), 1);
        this.a0 = new vk4(this, getContext());
        this.b0 = new tk4(this, getContext(), 4);
        this.c0 = new tk4(this, getContext(), 2);
        wcb wcbVar = new wcb(parentActivity, lk4Var, 1, null);
        this.c = wcbVar;
        addView(wcbVar);
        cvVar.setEmptyView(wcbVar);
        wcbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(ab7 ab7Var, boolean z) {
        return c(ab7Var, z, 0, null);
    }

    public static CharSequence c(ab7 ab7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (ab7Var == null || (message = ab7Var.k) == null) {
            return "";
        }
        if (ab7.c4(message)) {
            ca9 c = da9.f(ab7Var.K1).c(ab7.J1(ab7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (ab7Var.s4()) {
            return ab7Var.b1 ? hi6.M0(2131744818, null) : ab7Var.U0 ? hi6.M0(2131744819, null) : hi6.M0(2131744820, null);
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
        TLRPC.Message message2 = ab7Var.k;
        if (message2.saved_peer_id != null) {
            if (ab7Var.Q1() >= 0) {
                user = lj7.s1(dlc.t0).X1(Long.valueOf(ab7Var.Q1()));
                M0 = null;
            } else if (ab7Var.Q1() < 0) {
                M0 = lj7.s1(dlc.t0).M0(Long.valueOf(-ab7Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? lj7.s1(dlc.t0).X1(Long.valueOf(ab7Var.k.from_id.user_id)) : null;
            M0 = ab7Var.k.from_id.chat_id != 0 ? lj7.s1(dlc.t0).M0(Long.valueOf(ab7Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = ab7Var.k.from_id.channel_id != 0 ? lj7.s1(dlc.t0).M0(Long.valueOf(ab7Var.k.peer_id.channel_id)) : null;
            }
            M02 = ab7Var.k.peer_id.channel_id != 0 ? lj7.s1(dlc.t0).M0(Long.valueOf(ab7Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = ab7Var.k.peer_id.chat_id != 0 ? lj7.s1(dlc.t0).M0(Long.valueOf(ab7Var.k.peer_id.chat_id)) : null;
            }
            if (!bf2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (bf2.c0(M02) && (f2 = lj7.s1(dlc.t0).j4.f(M02.id, ab7.c2(ab7Var.K1, ab7Var.k, true, false))) != null) {
                    charSequence2 = os4.j(f2, null, null);
                }
                CharSequence m = qy3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(qy3.m(rlc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = qy3.m(rlc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (bf2.c0(M0) && (f = lj7.s1(dlc.t0).j4.f(M0.id, ab7.c2(ab7Var.K1, ab7Var.k, true, false))) != null) {
                charSequence3 = os4.j(f, null, null);
            }
            charSequence = qy3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        pk4 pk4Var = this.n0;
        pk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        pk4Var.setAlpha(f);
        pk4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Y6));
        hashSet.add(Integer.valueOf(cyb.Z6));
        hashSet.add(Integer.valueOf(cyb.e7));
        hashSet.add(Integer.valueOf(cyb.N8));
        hashSet.add(Integer.valueOf(cyb.W8));
        hashSet.add(Integer.valueOf(cyb.X8));
        hashSet.add(Integer.valueOf(cyb.w9));
        hashSet.add(Integer.valueOf(cyb.v9));
        hashSet.add(Integer.valueOf(cyb.t9));
        hashSet.add(Integer.valueOf(cyb.u9));
        hashSet.add(Integer.valueOf(cyb.s9));
        hashSet.add(Integer.valueOf(cyb.r9));
        hashSet.add(Integer.valueOf(cyb.q9));
        hashSet.add(Integer.valueOf(cyb.p9));
        hashSet.add(Integer.valueOf(cyb.o9));
        hashSet.add(Integer.valueOf(cyb.n9));
        hashSet.add(Integer.valueOf(cyb.m9));
        hashSet.add(Integer.valueOf(cyb.k9));
        hashSet.add(Integer.valueOf(cyb.j9));
        hashSet.add(Integer.valueOf(cyb.d9));
        hashSet.add(Integer.valueOf(cyb.g9));
        hashSet.add(Integer.valueOf(cyb.a9));
        hashSet.add(Integer.valueOf(cyb.c9));
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.V8));
        hashSet.add(Integer.valueOf(cyb.U8));
        hashSet.add(Integer.valueOf(cyb.Q8));
        hashSet.add(Integer.valueOf(cyb.P8));
        hashSet.add(Integer.valueOf(cyb.O8));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.si));
        hashSet.add(Integer.valueOf(cyb.ti));
        hashSet.add(Integer.valueOf(cyb.E6));
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.kj));
        hashSet.add(Integer.valueOf(cyb.ri));
        hashSet.add(Integer.valueOf(cyb.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (bf2.S(dlc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        cg9 cg9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ab7 ab7Var = (ab7) arrayList2.get(i2);
            TLRPC.Message message = ab7Var.k;
            String str = ab7Var.Y;
            long B0 = ab7.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (ab7Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(ab7Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(ab7Var);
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
        if (!z || (cg9Var = this.d) == null) {
            return;
        }
        cg9Var.f();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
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

    public final void e(int i, View view, ab7 ab7Var, int i2) {
        String str;
        if (ab7Var != null) {
            if (this.p0.u()) {
                this.p0.i(ab7Var, view, i2);
                return;
            }
            if (view instanceof ki3) {
                this.p0.p(ab7Var);
                return;
            }
            byte b = this.E.d;
            kk4 kk4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, kk4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof eoa) {
                    ((eoa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof ioa) {
                    ioa ioaVar = (ioa) view;
                    TLRPC.Document F0 = ab7Var.F0();
                    if (!ioaVar.H) {
                        if (ioaVar.G) {
                            wf4.H(k5.a(dlc.t0).a).g(F0);
                            ioaVar.f(true);
                            return;
                        } else {
                            ab7 message = ioaVar.getMessage();
                            message.P = true;
                            wf4.H(k5.a(dlc.t0).a).Z(F0, message, 0, 0);
                            ioaVar.f(true);
                            return;
                        }
                    }
                    if (!ab7Var.x()) {
                        bm.t2(ab7Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(ab7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, kk4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = io4.t(ab7Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, kk4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = ab7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ab7Var) == null) {
                                eVar.createArticleViewer(false).L(ab7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            jy3.D0(this.M, ab7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((loa) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        }
    }

    public final void f(ab7 ab7Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.h();
        }
        if (this.p0.u()) {
            this.p0.i(ab7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<gzb> getThemeDescriptions() {
        ArrayList<gzb> arrayList = new ArrayList<>();
        arrayList.add(new gzb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b5));
        arrayList.add(new gzb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.U6));
        int i = cyb.c7;
        cv cvVar = this.b;
        arrayList.add(new gzb(cvVar, TLObject.FLAG_13, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i));
        int i2 = cyb.e7;
        arrayList.add(new gzb(cvVar, TLObject.FLAG_14, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(cvVar, 8, new Class[]{ioa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (fzb) null, cyb.ij));
        arrayList.add(new gzb(cvVar, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, cyb.b6));
        arrayList.add(new gzb(cvVar, TLObject.FLAG_13, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(cvVar, TLObject.FLAG_14, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(cvVar, TLObject.FLAG_13, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(cvVar, TLObject.FLAG_14, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        wcb wcbVar = this.c;
        arrayList.add(new gzb(wcbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A6));
        arrayList.add(new gzb(wcbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [hk4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final pl4 pl4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (pl4Var == null ? (byte) -1 : pl4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = pl4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        hk4 hk4Var = this.e;
        if (hk4Var != null) {
            bm.r(hk4Var);
        }
        dx3 dx3Var = this.g0;
        bm.r(dx3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        wcb wcbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (pl4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            wcbVar.setVisibility(0);
            cg9 cg9Var = this.d;
            if (cg9Var != null) {
                cg9Var.f();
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
        cg9 cg9Var2 = this.d;
        if (cg9Var2 != null) {
            cg9Var2.f();
        }
        if (!z5) {
            dx3Var.run();
            wcbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            ok4 ok4Var = this.i0;
            if (ok4Var != null) {
                ((tj3) ok4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = dlc.t0;
        ?? r0 = new Runnable() { // from class: hk4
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
                final yk4 yk4Var = yk4.this;
                ArrayList arrayList5 = yk4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final pl4 pl4Var2 = pl4Var;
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
                        zl7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = pl4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : pl4Var2.e;
                    tL_messages_searchGlobal2.community = lj7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(yk4Var.x) && !arrayList5.isEmpty()) {
                        ab7 ab7Var = (ab7) o40.h(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = ab7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = yk4Var.w;
                        tL_messages_searchGlobal2.offset_peer = lj7.s1(i3).j1(ab7.C1(ab7Var.k.peer_id));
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
                    tL_messages_search.filter = pl4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : pl4Var2.e;
                    tL_messages_search.peer = lj7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(yk4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((ab7) o40.h(1, arrayList5)).f1();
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
                yk4Var.x = str5;
                yk4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                rl4.I1(yk4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new qmc() { // from class: ik4
                    @Override // qmc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                ab7 ab7Var2 = new ab7(i10, messages_messages.messages.get(i11), false, true);
                                ab7Var2.O5(str7, true);
                                arrayList10.add(ab7Var2);
                            }
                        }
                        final yk4 yk4Var2 = yk4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final pl4 pl4Var3 = pl4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        bm.f3(new Runnable() { // from class: jk4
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
                                ok4 ok4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                yk4 yk4Var3 = yk4.this;
                                rk4 rk4Var = yk4Var3.U;
                                wk4 wk4Var = yk4Var3.V;
                                ArrayList arrayList15 = yk4Var3.n;
                                SparseArray sparseArray2 = yk4Var3.h;
                                ArrayList arrayList16 = yk4Var3.e0;
                                HashMap hashMap = yk4Var3.r;
                                ArrayList arrayList17 = yk4Var3.d0;
                                ArrayList arrayList18 = yk4Var3.f;
                                cv cvVar2 = yk4Var3.b;
                                wcb wcbVar2 = yk4Var3.c;
                                if (i12 != yk4Var3.Q) {
                                    return;
                                }
                                yk4Var3.N = false;
                                if (tL_error != null) {
                                    kza kzaVar = wcbVar2.d;
                                    fd6 fd6Var = wcbVar2.e;
                                    kzaVar.setText(hi6.M0(2131745440, null));
                                    fd6Var.setVisibility(0);
                                    fd6Var.setText(hi6.M0(2131745447, null));
                                    wcbVar2.e(false, true);
                                    return;
                                }
                                wcbVar2.e(false, true);
                                kza kzaVar2 = wcbVar2.d;
                                fd6 fd6Var2 = wcbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                yk4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                zl7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                lj7.s1(i14).k4(messages_messages2.users, false);
                                lj7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                yk4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                yk4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    ab7 ab7Var3 = (ab7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = ab7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(ab7Var3);
                                    arrayList18.add(ab7Var3);
                                    sparseArray2.put(ab7Var3.f1(), ab7Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = yk4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(ab7Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(ab7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, ab7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(ab7Var3.f1(), ab7Var3);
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
                                if (arrayList18.size() > yk4Var3.P) {
                                    yk4Var3.P = arrayList18.size();
                                }
                                yk4Var3.O = arrayList18.size() >= yk4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                pl4 pl4Var4 = pl4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (pl4Var4 != null) {
                                    if (TextUtils.isEmpty(yk4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            kzaVar2.setText(hi6.M0(2131745441, null));
                                            byte b2 = pl4Var4.d;
                                            String M0 = b2 == 1 ? hi6.M0(2131745446, null) : b2 == 0 ? hi6.M0(2131745444, null) : b2 == 2 ? hi6.M0(2131745445, null) : b2 == 3 ? hi6.M0(2131745443, null) : hi6.M0(2131745442, null);
                                            fd6Var2.setVisibility(0);
                                            fd6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    kzaVar2.setText(hi6.M0(2131745440, null));
                                    fd6Var2.setVisibility(0);
                                    fd6Var2.setText(hi6.M0(2131745447, null));
                                } else {
                                    str8 = str9;
                                    kzaVar2.setText(hi6.M0(2131745440, null));
                                    fd6Var2.setVisibility(8);
                                }
                                if (pl4Var4 != null) {
                                    byte b3 = pl4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            yk4Var3.d = yk4Var3.W;
                                        } else if (b3 == 2) {
                                            yk4Var3.d = yk4Var3.a0;
                                        } else if (b3 == 3) {
                                            yk4Var3.d = yk4Var3.b0;
                                        } else if (b3 == 5) {
                                            yk4Var3.d = yk4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(yk4Var3.R)) {
                                        yk4Var3.d = wk4Var;
                                    } else {
                                        yk4Var3.d = rk4Var;
                                    }
                                } else {
                                    yk4Var3.d = rk4Var;
                                }
                                ig9 adapter = cvVar2.getAdapter();
                                cg9 cg9Var3 = yk4Var3.d;
                                if (adapter != cg9Var3) {
                                    cvVar2.setAdapter(cg9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (hi6.M0(2131745541, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || dlc.h(dlc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, dlc.h(dlc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        yk4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (hi6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                yk4Var3.f0 = true;
                                            }
                                        }
                                        ok4Var2 = yk4Var3.i0;
                                        i13 = r12;
                                        if (ok4Var2 != null) {
                                            ((tj3) ok4Var2).i(TextUtils.isEmpty(yk4Var3.R), arrayList17, arrayList16, yk4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    yk4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    ok4Var2 = yk4Var3.i0;
                                    i13 = r12;
                                    if (ok4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cvVar2.getChildAt(i20);
                                    if (childAt instanceof qo4) {
                                        i19 = RecyclerView.T(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cvVar2.removeView(view2);
                                }
                                if ((yk4Var3.l0.getVisibility() == 0 && cvVar2.getChildCount() == 0) || (cvVar2.getAdapter() != wk4Var && view2 != null)) {
                                    yk4Var3.getViewTreeObserver().addOnPreDrawListener(new e52(yk4Var3, (qo4) view2, i19, b));
                                }
                                yk4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        lk4 lk4Var = this.l0;
        if (pl4Var == null) {
            lk4Var.setViewType(1);
            return;
        }
        byte b = pl4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                lk4Var.setViewType(2);
                return;
            } else {
                lk4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            lk4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            lk4Var.setViewType(4);
        } else if (b == 2) {
            lk4Var.setViewType(5);
        }
    }

    public final void i(ok4 ok4Var, boolean z) {
        this.i0 = ok4Var;
        if (!z || ok4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((tj3) ok4Var).i(false, arrayList, this.e0, this.f0);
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
        int i = dlc.t0;
        this.r0 = i;
        rv7.f(i).b(this, rv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.r0).n(this, rv7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cg9 cg9Var;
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
        if (b != b2 && (cg9Var = this.d) == this.V) {
            this.s0 = true;
            cg9Var.f();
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
        pk4 pk4Var = this.n0;
        rm0 c = tm0Var.c(pk4Var, xm0Var, false);
        pk4Var.b = c;
        c.s(bm.M(11.5f));
        pk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(f6a f6aVar) {
        this.j0 = f6aVar;
    }

    public void setUiCallback(xk4 xk4Var) {
        this.p0 = xk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // vxb
    public final void updateColors() {
        try {
            pk4 pk4Var = this.n0;
            if (pk4Var != null) {
                pk4Var.updateColors();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
