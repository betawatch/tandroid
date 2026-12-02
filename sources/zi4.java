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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zi4 extends FrameLayout implements xsb, kr7, y94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public qj4 E;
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
    public final ri4 T;
    public final si4 U;
    public final xi4 V;
    public final ui4 W;
    public final qm0 a;
    public final wi4 a0;
    public final eu b;
    public final ui4 b0;
    public final a8b c;
    public final ui4 c0;
    public tb9 d;
    public final ArrayList d0;
    public hi4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final lv3 g0;
    public final SparseArray h;
    public final ki4 h0;
    public pi4 i0;
    public f2a j0;
    public final a86 k0;
    public final mi4 l0;
    public final on m0;
    public final ArrayList n;
    public final qi4 n0;
    public final zw3 o0;
    public yi4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public zi4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new ri4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new lv3(this, (byte) 5);
        this.h0 = new ki4(this);
        this.m0 = new on((int[]) null);
        this.o0 = new zw3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        cub.h(etb.d6, null, this);
        eu euVar = new eu((byte) 19, (Context) parentActivity, (Object) this);
        this.b = euVar;
        euVar.setOnItemClickListener(new s1d(this, (byte) 1));
        euVar.setOnItemLongClickListener(new li4((Object) this, (byte) 0));
        a86 a86Var = new a86();
        this.k0 = a86Var;
        euVar.setLayoutManager(a86Var);
        mi4 mi4Var = new mi4((byte) 0, parentActivity, this);
        this.l0 = mi4Var;
        addView(mi4Var);
        addView(euVar);
        euVar.setSectionsType(2);
        euVar.setSkipDrawSection(true);
        euVar.setOnScrollListener(new ni4(this));
        qi4 qi4Var = new qi4(parentActivity);
        this.n0 = qi4Var;
        String u = ue6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(qi4Var.c, u)) {
            qi4Var.c = u;
            qi4Var.a.t(u, true, true);
        }
        addView(qi4Var, vxe.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new si4(this);
        this.V = new xi4(this, getContext());
        this.W = new ui4(this, getContext(), 1);
        this.a0 = new wi4(this, getContext());
        this.b0 = new ui4(this, getContext(), 4);
        this.c0 = new ui4(this, getContext(), 2);
        a8b a8bVar = new a8b(parentActivity, mi4Var, 1, null);
        this.c = a8bVar;
        addView(a8bVar);
        euVar.setEmptyView(a8bVar);
        a8bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(z77 z77Var, boolean z) {
        return c(z77Var, z, 0, null);
    }

    public static CharSequence c(z77 z77Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (z77Var == null || (message = z77Var.k) == null) {
            return "";
        }
        if (z77.a4(message)) {
            s59 c = t59.f(z77Var.K1).c(z77.I1(z77Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (z77Var.q4()) {
            return z77Var.b1 ? ue6.M0(2131744902, null) : z77Var.U0 ? ue6.M0(2131744903, null) : ue6.M0(2131744904, null);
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
            zn2 zn2Var = new zn2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                zn2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = z77Var.k;
        if (message2.saved_peer_id != null) {
            if (z77Var.P1() >= 0) {
                user = fg7.s1(dgc.t0).X1(Long.valueOf(z77Var.P1()));
                M0 = null;
            } else if (z77Var.P1() < 0) {
                M0 = fg7.s1(dgc.t0).M0(Long.valueOf(-z77Var.P1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? fg7.s1(dgc.t0).X1(Long.valueOf(z77Var.k.from_id.user_id)) : null;
            M0 = z77Var.k.from_id.chat_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(z77Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = z77Var.k.from_id.channel_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(z77Var.k.peer_id.channel_id)) : null;
            }
            M02 = z77Var.k.peer_id.channel_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(z77Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = z77Var.k.peer_id.chat_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(z77Var.k.peer_id.chat_id)) : null;
            }
            if (!ae2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (ae2.c0(M02) && (f2 = fg7.s1(dgc.t0).h4.f(M02.id, z77.b2(z77Var.K1, z77Var.k, true, false))) != null) {
                    charSequence2 = qq4.k(f2, null, null);
                }
                CharSequence m = yw3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(yw3.m(rgc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = yw3.m(rgc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (ae2.c0(M0) && (f = fg7.s1(dgc.t0).h4.f(M0.id, z77.b2(z77Var.K1, z77Var.k, true, false))) != null) {
                charSequence3 = qq4.k(f, null, null);
            }
            charSequence = yw3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        qi4 qi4Var = this.n0;
        qi4Var.setTranslationY((1.0f - f) * (-gl.M(24.0f)));
        qi4Var.setAlpha(f);
        qi4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.k7));
        hashSet.add(Integer.valueOf(etb.T8));
        hashSet.add(Integer.valueOf(etb.c9));
        hashSet.add(Integer.valueOf(etb.d9));
        hashSet.add(Integer.valueOf(etb.C9));
        hashSet.add(Integer.valueOf(etb.B9));
        hashSet.add(Integer.valueOf(etb.z9));
        hashSet.add(Integer.valueOf(etb.A9));
        hashSet.add(Integer.valueOf(etb.y9));
        hashSet.add(Integer.valueOf(etb.x9));
        hashSet.add(Integer.valueOf(etb.w9));
        hashSet.add(Integer.valueOf(etb.v9));
        hashSet.add(Integer.valueOf(etb.u9));
        hashSet.add(Integer.valueOf(etb.t9));
        hashSet.add(Integer.valueOf(etb.s9));
        hashSet.add(Integer.valueOf(etb.q9));
        hashSet.add(Integer.valueOf(etb.p9));
        hashSet.add(Integer.valueOf(etb.j9));
        hashSet.add(Integer.valueOf(etb.m9));
        hashSet.add(Integer.valueOf(etb.g9));
        hashSet.add(Integer.valueOf(etb.i9));
        hashSet.add(Integer.valueOf(etb.Z8));
        hashSet.add(Integer.valueOf(etb.X8));
        hashSet.add(Integer.valueOf(etb.b9));
        hashSet.add(Integer.valueOf(etb.a9));
        hashSet.add(Integer.valueOf(etb.W8));
        hashSet.add(Integer.valueOf(etb.V8));
        hashSet.add(Integer.valueOf(etb.U8));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.Ai));
        hashSet.add(Integer.valueOf(etb.Bi));
        hashSet.add(Integer.valueOf(etb.K6));
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.sj));
        hashSet.add(Integer.valueOf(etb.zi));
        hashSet.add(Integer.valueOf(etb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (ae2.S(dgc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        tb9 tb9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            z77 z77Var = (z77) arrayList2.get(i2);
            TLRPC.Message message = z77Var.k;
            String str = z77Var.Y;
            long B0 = z77.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (z77Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(z77Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(z77Var);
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
        if (!z || (tb9Var = this.d) == null) {
            return;
        }
        tb9Var.f();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            eu euVar = this.b;
            int childCount = euVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (euVar.getChildAt(i3) instanceof tg3) {
                    ((tg3) euVar.getChildAt(i3)).j0(0, true);
                }
                euVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, z77 z77Var, int i2) {
        String str;
        if (z77Var != null) {
            if (this.p0.j0()) {
                this.p0.s(z77Var, view, i2);
                return;
            }
            if (view instanceof tg3) {
                this.p0.w(z77Var);
                return;
            }
            byte b = this.E.d;
            ki4 ki4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, ki4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof uja) {
                    ((uja) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof yja) {
                    yja yjaVar = (yja) view;
                    TLRPC.Document F0 = z77Var.F0();
                    if (!yjaVar.H) {
                        if (yjaVar.G) {
                            ud4.H(k5.a(dgc.t0).a).g(F0);
                            yjaVar.f(true);
                            return;
                        } else {
                            z77 message = yjaVar.getMessage();
                            message.P = true;
                            ud4.H(k5.a(dgc.t0).a).Z(F0, message, 0, 0);
                            yjaVar.f(true);
                            return;
                        }
                    }
                    if (!z77Var.x()) {
                        gl.r2(z77Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(z77Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, ki4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList u = nf4.u(z77Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, ki4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = z77Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var) == null) {
                                eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            rw3.D0(this.M, z77Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((bka) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void f(z77 z77Var, View view, int i) {
        if (!this.p0.j0()) {
            this.p0.i();
        }
        if (this.p0.j0()) {
            this.p0.s(z77Var, view, i);
        }
    }

    public final void g(String str) {
        if (gl.E3(str)) {
            ij.n0(this.M, str, true, true);
        } else {
            y01.u(this.L, str);
        }
    }

    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        arrayList.add(new eub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        int i = etb.i7;
        eu euVar = this.b;
        arrayList.add(new eub(euVar, TLObject.FLAG_13, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.k7;
        arrayList.add(new eub(euVar, TLObject.FLAG_14, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(euVar, 8, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.qj));
        arrayList.add(new eub(euVar, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(euVar, TLObject.FLAG_13, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(euVar, TLObject.FLAG_14, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(euVar, TLObject.FLAG_13, new Class[]{bka.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(euVar, TLObject.FLAG_14, new Class[]{bka.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        a8b a8bVar = this.c;
        arrayList.add(new eub(a8bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
        arrayList.add(new eub(a8bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [hi4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final qj4 qj4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (qj4Var == null ? (byte) -1 : qj4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = qj4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        hi4 hi4Var = this.e;
        if (hi4Var != null) {
            gl.r(hi4Var);
        }
        lv3 lv3Var = this.g0;
        gl.r(lv3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        a8b a8bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (qj4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            a8bVar.setVisibility(0);
            tb9 tb9Var = this.d;
            if (tb9Var != null) {
                tb9Var.f();
            }
            this.Q++;
            eu euVar = this.b;
            if (euVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                euVar.getPinnedHeader().setAlpha(0.0f);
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
        tb9 tb9Var2 = this.d;
        if (tb9Var2 != null) {
            tb9Var2.f();
        }
        if (!z5) {
            lv3Var.run();
            a8bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            pi4 pi4Var = this.i0;
            if (pi4Var != null) {
                ((di3) pi4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = dgc.t0;
        ?? r0 = new Runnable() { // from class: hi4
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
                final zi4 zi4Var = zi4.this;
                ArrayList arrayList5 = zi4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final qj4 qj4Var2 = qj4Var;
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
                        vi7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = qj4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : qj4Var2.e;
                    tL_messages_searchGlobal2.community = fg7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(zi4Var.x) && !arrayList5.isEmpty()) {
                        z77 z77Var = (z77) m00.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = z77Var.e1();
                        tL_messages_searchGlobal2.offset_rate = zi4Var.w;
                        tL_messages_searchGlobal2.offset_peer = fg7.s1(i3).j1(z77.B1(z77Var.k.peer_id));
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
                    tL_messages_search.filter = qj4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : qj4Var2.e;
                    tL_messages_search.peer = fg7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(zi4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((z77) m00.g(1, arrayList5)).e1();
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
                zi4Var.x = str5;
                zi4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                sj4.H1(zi4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new ohc() { // from class: ii4
                    @Override // ohc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                z77 z77Var2 = new z77(i10, messages_messages.messages.get(i11), false, true);
                                z77Var2.J5(str7, true);
                                arrayList10.add(z77Var2);
                            }
                        }
                        final zi4 zi4Var2 = zi4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final qj4 qj4Var3 = qj4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        gl.d3(new Runnable() { // from class: ji4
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
                                pi4 pi4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                zi4 zi4Var3 = zi4.this;
                                si4 si4Var = zi4Var3.U;
                                xi4 xi4Var = zi4Var3.V;
                                ArrayList arrayList15 = zi4Var3.n;
                                SparseArray sparseArray2 = zi4Var3.h;
                                ArrayList arrayList16 = zi4Var3.e0;
                                HashMap hashMap = zi4Var3.r;
                                ArrayList arrayList17 = zi4Var3.d0;
                                ArrayList arrayList18 = zi4Var3.f;
                                eu euVar2 = zi4Var3.b;
                                a8b a8bVar2 = zi4Var3.c;
                                if (i12 != zi4Var3.Q) {
                                    return;
                                }
                                zi4Var3.N = false;
                                if (tL_error != null) {
                                    sua suaVar = a8bVar2.d;
                                    t96 t96Var = a8bVar2.e;
                                    suaVar.setText(ue6.M0(2131745515, null));
                                    t96Var.setVisibility(0);
                                    t96Var.setText(ue6.M0(2131745522, null));
                                    a8bVar2.e(false, true);
                                    return;
                                }
                                a8bVar2.e(false, true);
                                sua suaVar2 = a8bVar2.d;
                                t96 t96Var2 = a8bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                zi4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                vi7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                fg7.s1(i14).j4(messages_messages2.users, false);
                                fg7.s1(i14).c4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                zi4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                zi4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    z77 z77Var3 = (z77) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = z77Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(z77Var3);
                                    arrayList18.add(z77Var3);
                                    sparseArray2.put(z77Var3.e1(), z77Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = zi4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(z77Var3.e1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(z77Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, z77Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(z77Var3.e1(), z77Var3);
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
                                if (arrayList18.size() > zi4Var3.P) {
                                    zi4Var3.P = arrayList18.size();
                                }
                                zi4Var3.O = arrayList18.size() >= zi4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                qj4 qj4Var4 = qj4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (qj4Var4 != null) {
                                    if (TextUtils.isEmpty(zi4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            suaVar2.setText(ue6.M0(2131745516, null));
                                            byte b2 = qj4Var4.d;
                                            String M0 = b2 == 1 ? ue6.M0(2131745521, null) : b2 == 0 ? ue6.M0(2131745519, null) : b2 == 2 ? ue6.M0(2131745520, null) : b2 == 3 ? ue6.M0(2131745518, null) : ue6.M0(2131745517, null);
                                            t96Var2.setVisibility(0);
                                            t96Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    suaVar2.setText(ue6.M0(2131745515, null));
                                    t96Var2.setVisibility(0);
                                    t96Var2.setText(ue6.M0(2131745522, null));
                                } else {
                                    str8 = str9;
                                    suaVar2.setText(ue6.M0(2131745515, null));
                                    t96Var2.setVisibility(8);
                                }
                                if (qj4Var4 != null) {
                                    byte b3 = qj4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            zi4Var3.d = zi4Var3.W;
                                        } else if (b3 == 2) {
                                            zi4Var3.d = zi4Var3.a0;
                                        } else if (b3 == 3) {
                                            zi4Var3.d = zi4Var3.b0;
                                        } else if (b3 == 5) {
                                            zi4Var3.d = zi4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(zi4Var3.R)) {
                                        zi4Var3.d = xi4Var;
                                    } else {
                                        zi4Var3.d = si4Var;
                                    }
                                } else {
                                    zi4Var3.d = si4Var;
                                }
                                cc9 adapter = euVar2.getAdapter();
                                tb9 tb9Var3 = zi4Var3.d;
                                if (adapter != tb9Var3) {
                                    euVar2.setAdapter(tb9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (ue6.M0(2131745616, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || dgc.h(dgc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, dgc.h(dgc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        zi4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (ue6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                zi4Var3.f0 = true;
                                            }
                                        }
                                        pi4Var2 = zi4Var3.i0;
                                        i13 = r12;
                                        if (pi4Var2 != null) {
                                            ((di3) pi4Var2).i(TextUtils.isEmpty(zi4Var3.R), arrayList17, arrayList16, zi4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    zi4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    pi4Var2 = zi4Var3.i0;
                                    i13 = r12;
                                    if (pi4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = euVar2.getChildAt(i20);
                                    if (childAt instanceof rm4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    euVar2.removeView(view2);
                                }
                                if ((zi4Var3.l0.getVisibility() == 0 && euVar2.getChildCount() == 0) || (euVar2.getAdapter() != xi4Var && view2 != null)) {
                                    zi4Var3.getViewTreeObserver().addOnPreDrawListener(new m42(zi4Var3, (rm4) view2, i19, b));
                                }
                                zi4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        gl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        mi4 mi4Var = this.l0;
        if (qj4Var == null) {
            mi4Var.setViewType(1);
            return;
        }
        byte b = qj4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                mi4Var.setViewType(2);
                return;
            } else {
                mi4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            mi4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            mi4Var.setViewType(4);
        } else if (b == 2) {
            mi4Var.setViewType(5);
        }
    }

    public final void i(pi4 pi4Var, boolean z) {
        this.i0 = pi4Var;
        if (!z || pi4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((di3) pi4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        eu euVar = this.b;
        if (z) {
            euVar.w1(0, i, 0, i2);
        } else {
            euVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) euVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = dgc.t0;
        this.r0 = i;
        or7.f(i).b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.r0).n(this, or7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tb9 tb9Var;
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
        if (b != b2 && (tb9Var = this.d) == this.V) {
            this.s0 = true;
            tb9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        zl0 zl0Var = new zl0(null);
        zl0Var.e = new i00((byte) 17);
        zl0Var.f(385875968, 402653183);
        zl0Var.e(385875968, 402653183);
        zl0Var.d(0, 0);
        zl0Var.f = 1.0f;
        zl0Var.h = 1.0f;
        qi4 qi4Var = this.n0;
        ul0 c = wl0Var.c(qi4Var, zl0Var, false);
        qi4Var.b = c;
        c.s(gl.M(11.5f));
        qi4Var.b.r(gl.M(5.0f));
    }

    public void setChatPreviewDelegate(f2a f2aVar) {
        this.j0 = f2aVar;
    }

    public void setUiCallback(yi4 yi4Var) {
        this.p0 = yi4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // xsb
    public final void updateColors() {
        try {
            qi4 qi4Var = this.n0;
            if (qi4Var != null) {
                qi4Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
