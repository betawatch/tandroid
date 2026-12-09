// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zs7 extends e implements bp6, zu7, pad {
    public static final pd4 F0 = new pd4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final hl4[] D0;
    public ol3 E;
    public sm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public mz8 I;
    public l61 J;
    public Boolean K;
    public ps7 L;
    public eua M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public zr7 S;
    public dua T;
    public boolean U;
    public final ws7 V;
    public final HashMap W;
    public final HashMap X;
    public final rs7[] Y;
    public final nd4[] Z;
    public s45 a;
    public final zr7 a0;
    public final vs7[] b;
    public final xd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public int f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public byte i0;
    public final HashSet j0;
    public final HashSet k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public HashSet n0;
    public final fu7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final bt7[] s0;
    public ia9 t0;
    public ia9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public ts1 x;
    public boolean x0;
    public ns7 y;
    public int y0;
    public yl5 z0;

    public zs7() {
        super(null);
        byte b = 0;
        this.b = new vs7[]{new vs7(), new vs7(), new vs7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = bna.R0;
        this.R = "";
        boolean z = xi7.e1().getBoolean("news_expanded", false);
        this.U = z;
        float f = z ? 1.0f : 0.0f;
        this.V = new ws7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new rs7[3];
        this.Z = new nd4[3];
        this.a0 = new zr7(this, (byte) 9);
        this.b0 = new xd4(new hu3((byte) 23), new id4(od4.i(this.currentAccount), b));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new fu7(this.currentAccount, new as7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new bt7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new hl4[2];
    }

    public static TLRPC.Message A1(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.Message message = (TLRPC.Message) obj;
            if (message != null && !TextUtils.isEmpty(message.message)) {
                return message;
            }
        }
        return (TLRPC.Message) arrayList.get(0);
    }

    public static String C1(int i, pa7 pa7Var) {
        return i + "_" + pa7.B0(pa7Var.k) + "_" + pa7Var.f1();
    }

    public static String G1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(pa7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void I0(int i, hl4 hl4Var, hl7 hl7Var, ArrayList arrayList) {
        if (hl7Var != null) {
            ArrayList arrayList2 = hl7Var.c;
            ArrayList arrayList3 = hl7Var.b;
            if (!arrayList3.isEmpty()) {
                xi7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                xi7.s1(i).d4(arrayList2, true);
            }
        }
        hl4Var.b = hl7Var;
        hl4Var.c = arrayList;
        hl4Var.a = true;
        yb5 yb5Var = (yb5) hl4Var.d;
        hl4Var.d = null;
        if (yb5Var != null) {
            yb5Var.run();
        }
    }

    public static boolean R0(vs7 vs7Var) {
        ArrayList arrayList = vs7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static boolean S0(vs7 vs7Var) {
        ArrayList arrayList = vs7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof pa7) {
                return true;
            }
        }
        return false;
    }

    public static float U0(View view, float f) {
        int height;
        if (view instanceof qc4) {
            qc4 qc4Var = (qc4) view;
            if (f < 0.0f) {
                f = qc4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), qc4Var.g0, qc4Var.h0);
        } else {
            if (view instanceof zb4) {
                zb4 zb4Var = (zb4) view;
                if (f < 0.0f) {
                    f = zb4Var.getProgress();
                }
                return (1.0f - zb4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), zb4Var.S.p, zb4Var.T.p);
            }
            height = view.getHeight();
        }
        return height;
    }

    public static void X1(vs7 vs7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = vs7Var.a;
            HashSet hashSet = vs7Var.b;
            if (i >= arrayList.size()) {
                return;
            }
            if ((arrayList.get(i) instanceof pa7) && (i2 = i2 + 1) > 300) {
                int i3 = i - 1;
                pa7 pa7Var = (pa7) arrayList.remove(i);
                ArrayList arrayList2 = (ArrayList) vs7Var.c.remove(pa7Var);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        pa7 pa7Var2 = (pa7) obj;
                        if (pa7Var2 != null && pa7Var2.k != null) {
                            hashSet.remove(pa7.B0(pa7Var2.k) + ":" + pa7Var2.k.id);
                        }
                    }
                } else if (pa7Var.k != null) {
                    hashSet.remove(pa7.B0(pa7Var.k) + ":" + pa7Var.k.id);
                }
                i = i3;
            }
            i++;
        }
    }

    public static boolean Y0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 == null || (i = feedPosition.date) > (i2 = feedPosition2.date)) {
            return true;
        }
        return i == i2 && feedPosition.id > feedPosition2.id;
    }

    public static void h0(dd4 dd4Var, int i, HashSet hashSet) {
        ArrayList arrayList = dd4Var.i;
        String l = fu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = fu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = ndc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = fu7.i(((fdc) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        String lowerCase = TextUtils.isEmpty(language) ? "en" : language.toLowerCase();
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String A0 = dcc.A0(dcc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new bd4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                dd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747931, null).concat(" ￼"));
        wo2 wo2Var = new wo2(R.drawable.news_chevron_down, 2);
        wo2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new bd4(spannableStringBuilder, "more", null));
    }

    public static void k0(ViewGroup viewGroup, boolean z) {
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        viewGroup.animate().alpha(z ? 1.0f : 0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t63.h).withEndAction(z ? null : new o97(viewGroup, (byte) 15)).start();
    }

    public static void q0(vs7 vs7Var, List list, pd4 pd4Var) {
        HashMap hashMap = vs7Var.d;
        if (pd4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(G1(message))) {
                    hashMap.put(G1(message), pd4Var);
                }
            }
        }
    }

    public final qi2 A0(Context context) {
        la9 la9Var = new la9(context);
        la9Var.f(R.raw.utyan_empty, dv7.N1, dv7.N1, null);
        la9Var.d();
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131745464, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(kh6.M0(2131745471, null));
        textView2.setTextSize(14.0f);
        lxb.X(textView2, nwb.y6, getResourceProvider());
        textView2.setGravity(17);
        qi2 qi2Var = new qi2(context, textView, textView2, la9Var);
        qi2Var.setOrientation(1);
        qi2Var.setGravity(17);
        qi2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        qi2Var.addView(la9Var, k1f.t(dv7.N1, dv7.N1, 1, 0, 0, 0, 16));
        qi2Var.addView(textView, k1f.o(-1, -2));
        qi2Var.addView(textView2, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return qi2Var;
    }

    @Override // bp6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final us7 B0(Context context, int i) {
        vs7 vs7Var = this.b[i];
        us7 us7Var = new us7(this, context, i, new f((Object) this, i, (Object) vs7Var, (Object) context, (byte) 7), new wf((Object) this, i, (Object) vs7Var, (byte) 10), new qh((Object) this, i, (byte) 16));
        us7Var.setClipToPadding(false);
        us7Var.setPadding(0, M0(), 0, N0(i));
        us7Var.j(new qs7(this, i, us7Var, vs7Var));
        this.glassEngine.b(us7Var);
        return us7Var;
    }

    public final void B1(int i) {
        us7 us7Var;
        int height;
        int i2;
        int i3;
        bt7 bt7Var;
        View view;
        Integer num;
        bt7 g0 = g0(i);
        vs7 vs7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (this.h) {
                return;
            }
            us7 us7Var2 = vs7Var.g;
            HashMap hashMap = vs7Var.J;
            if (us7Var2 == null || !vs7Var.t) {
                return;
            }
            if ((vs7Var.s && vs7Var.x) || vs7Var.v || X0() || (height = (us7Var = vs7Var.g).getHeight()) <= 0) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < us7Var.getChildCount(); i4++) {
                View childAt = us7Var.getChildAt(i4);
                if (childAt instanceof qc4) {
                    qc4 qc4Var = (qc4) childAt;
                    if (qc4Var.getMessage() != null) {
                        String G1 = G1(qc4Var.getMessage().k);
                        hashMap2.put(G1, childAt);
                        hashMap.put(G1, Integer.valueOf(childAt.getHeight()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = vs7Var.a;
            int size = arrayList4.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList4.get(i5);
                i5++;
                if (obj instanceof pa7) {
                    arrayList3.add(G1(((pa7) obj).k));
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i6 = 1;
            int i7 = -1;
            for (int size2 = arrayList3.size() - 1; size2 >= 0 && i7 < 0; size2--) {
                if (hashMap2.containsKey(arrayList3.get(size2))) {
                    i7 = size2;
                }
            }
            float f = 0.0f;
            while (hashMap.values().iterator().hasNext()) {
                f += ((Integer) r10.next()).intValue();
            }
            float size3 = hashMap.isEmpty() ? height / 4.0f : f / hashMap.size();
            int i8 = 0;
            while (true) {
                if (arrayList2.isEmpty()) {
                    break;
                }
                at7 at7Var = arrayList.isEmpty() ? null : (at7) k10.g(i6, arrayList);
                int indexOf = at7Var == null ? -1 : arrayList3.indexOf(at7Var.i);
                if (at7Var == null) {
                    i2 = i6;
                    i3 = g0.e;
                } else {
                    if (indexOf < 0) {
                        break;
                    }
                    i2 = i6;
                    i3 = g0.f;
                }
                int i9 = i3 + indexOf;
                int size4 = (at7Var == null || !vs7Var.u) ? arrayList3.size() : arrayList3.size() - 1;
                int i10 = indexOf + 1;
                float f2 = 0.0f;
                while (true) {
                    bt7Var = g0;
                    if (i10 >= size4) {
                        break;
                    }
                    View view2 = (View) hashMap2.get(arrayList3.get(i10));
                    int i11 = (view2 != null || i10 <= i7) ? 0 : i2;
                    if (i11 != 0 && at7Var != null) {
                        break;
                    }
                    if (view2 != null) {
                        view = view2;
                        num = Integer.valueOf(view2.getHeight());
                    } else {
                        view = view2;
                        num = (Integer) hashMap.get(arrayList3.get(i10));
                    }
                    f2 += num != null ? num.intValue() : size3;
                    if (i10 >= i9 && (at7Var == null || f2 >= (height << 1))) {
                        if (view != null) {
                            if (view.getBottom() >= height) {
                                break;
                            }
                        } else {
                            if (i11 != 0) {
                                break;
                            }
                        }
                    }
                    i10++;
                    g0 = bt7Var;
                }
                i10 = -1;
                if (i10 < 0 && at7Var == null && vs7Var.u) {
                    i10 = Math.min(i9, arrayList3.size() - 1);
                }
                if (i10 < 0) {
                    break;
                }
                at7 at7Var2 = (at7) arrayList2.remove(0);
                at7Var2.i = (String) arrayList3.get(i10);
                arrayList.add(at7Var2);
                i6 = i2;
                i8 = i6;
                g0 = bt7Var;
            }
            i2 = i6;
            if (i8 != 0) {
                Y1(vs7Var);
            }
            at7 at7Var3 = arrayList.isEmpty() ? null : (at7) k10.g(i2, arrayList);
            if (arrayList2.isEmpty()) {
                if (at7Var3 == null || (arrayList3.indexOf(at7Var3.i) <= i7 && !vs7Var.u)) {
                    I1(i);
                }
            }
        }
    }

    public final void C0(Context context, int i) {
        vs7 vs7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        xs7 xs7Var = new xs7(context);
        sm0 sm0Var = this.E0;
        sm0 sm0Var2 = sm0Var;
        if (sm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(nwb.d6));
            sm0 sm0Var3 = new sm0(s45Var, s45Var, s45Var);
            this.E0 = sm0Var3;
            sm0Var2 = sm0Var3;
        }
        qm0 c = sm0Var2.c(xs7Var, new jm0(nwb.d6, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        xs7Var.setBackground(c);
        xs7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        w7f.b(xs7Var, 0.02f, 1.2f);
        int i2 = nwb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(nwb.Di);
        int r1 = nwb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(nwb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.news_arrow_up);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, k1f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(kh6.M0(2131747966, null));
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 5, 0, 0, 0));
        xs7Var.addView(linearLayout, k1f.e(-2, -1, 17));
        xs7Var.setOnClickListener(new w0(this, i, (byte) 14));
        xs7Var.setVisibility(4);
        xs7Var.setAlpha(0.0f);
        frameLayout.addView(xs7Var, k1f.e(-2, -1, 17));
        vs7Var.j = frameLayout;
        vs7Var.k = xs7Var;
        vs7Var.l = linearLayout;
        vs7Var.m = imageView;
        vs7Var.n = textView;
        vs7Var.o = Boolean.FALSE;
    }

    public final void D0(String str) {
        HashSet g = qt7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            qt7.o(this.currentAccount, g);
            qt7.k(this.currentAccount, null);
        }
        p0();
        boolean[] zArr = new boolean[1];
        m41.b0(this).K(R.raw.msg_translate, dcc.z0(bm.V2(kh6.a0(null, null, zArr[0] ? 2131754349 : 2131754348, dcc.F0(str, zArr, null, true)))), kh6.M0(2131745159, null), new zr7(this, (byte) 14)).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(int i) {
        bic bicVar;
        int M0;
        boolean z;
        int i2;
        ArrayList<pa7> arrayList;
        TLRPC.PhotoSize x;
        oc4 oc4Var;
        if (this.h || i < 0) {
            return;
        }
        vs7[] vs7VarArr = this.b;
        if (i < vs7VarArr.length) {
            vs7 vs7Var = vs7VarArr[i];
            us7 us7Var = vs7Var.g;
            ArrayList arrayList2 = vs7Var.a;
            if (us7Var == null || (bicVar = us7Var.h3) == null || arrayList2.isEmpty() || (M0 = us7Var.g3.M0()) < 0) {
                return;
            }
            int[] iArr = this.B0;
            if (M0 != iArr[i]) {
                iArr[i] = M0;
                while (true) {
                    z = false;
                    if (M0 < 0) {
                        break;
                    }
                    sgc G = bicVar.G(M0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof pa7) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    i3 = -1;
                                    break;
                                } else if (arrayList2.get(i3) == obj) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            if (i3 >= 0) {
                                i2 = i3 + 1;
                            }
                        }
                    }
                    M0--;
                }
                i2 = 0;
                hf4 fileLoader = getFileLoader();
                int i4 = 0;
                while (i2 < arrayList2.size() && i4 < 6) {
                    Object obj2 = arrayList2.get(i2);
                    if (obj2 instanceof pa7) {
                        i4++;
                        pa7 pa7Var = (pa7) obj2;
                        ArrayList arrayList3 = (ArrayList) vs7Var.c.get(pa7Var);
                        ws7 ws7Var = (ws7) this.W.get(C1(i, pa7Var));
                        if (ws7Var == null) {
                            ws7Var = this.V;
                        }
                        boolean z2 = ws7Var.a > 0.0f ? true : z;
                        if (arrayList3 != null) {
                            boolean isEmpty = arrayList3.isEmpty();
                            arrayList = arrayList3;
                        }
                        arrayList = Collections.singletonList(pa7Var);
                        ?? r9 = z;
                        for (pa7 pa7Var2 : arrayList) {
                            if (r9 < 3) {
                                int i5 = qc4.R0;
                                int a1 = z2 ? bm.a1(z) : bm.M(72.0f);
                                boolean z3 = !z2;
                                TLRPC.Photo s = qc4.s(pa7Var2);
                                vs7 vs7Var2 = vs7Var;
                                if (s != null) {
                                    TLRPC.PhotoSize x2 = hf4.x(s.sizes, a1, z3, null, true);
                                    if (x2 != null && x2.location != null) {
                                        oc4Var = new oc4(ws5.i(x2, s), x2);
                                    }
                                    oc4Var = null;
                                } else {
                                    TLRPC.Document F02 = pa7Var2.F0();
                                    if (F02 != null && (x = hf4.x(F02.thumbs, a1, z3, null, true)) != null && x.location != null) {
                                        oc4Var = new oc4(ws5.c(x, F02), x);
                                    }
                                    oc4Var = null;
                                }
                                if (oc4Var == null) {
                                    vs7Var = vs7Var2;
                                } else {
                                    TLRPC.PhotoSize photoSize = oc4Var.b;
                                    int i6 = (r9 == true ? 1 : 0) + 1;
                                    String s2 = hf4.s(null, photoSize);
                                    if (!TextUtils.isEmpty(s2)) {
                                        HashMap hashMap = this.A0;
                                        if (!hashMap.containsKey(s2)) {
                                            fileLoader.getClass();
                                            if (!hf4.L(photoSize, "jpg", true, true).exists()) {
                                                hashMap.put(s2, new ys7(pa7Var, photoSize, i));
                                                fileLoader.X(oc4Var.a, pa7Var2, "jpg", 0, 1);
                                            }
                                        }
                                    }
                                    vs7Var = vs7Var2;
                                    r9 = i6;
                                }
                                z = false;
                                r9 = r9;
                            }
                        }
                    }
                    i2++;
                    vs7Var = vs7Var;
                    z = false;
                }
            }
        }
    }

    public final String E0(int i, pa7 pa7Var) {
        String j;
        if (i == 0 && pa7Var != null && fu7.f(this.currentAccount)) {
            TLRPC.Message message = pa7Var.k;
            fu7 fu7Var = this.o0;
            if (fu7Var.k(message) != 0 && (j = fu7Var.j(pa7Var.k)) != null && !"?".equals(j) && dcc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void E1(kw1 kw1Var, int i, pa7 pa7Var) {
        rd4 F02 = F0(i, pa7Var, "open_post", null);
        pd4 pd4Var = F02.f;
        if (pd4Var != null) {
            kw1Var.Hb = new c01(pd4Var, new int[]{F02.d}, pa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        kw1Var.Ib = F02;
    }

    public final rd4 F0(int i, pa7 pa7Var, String str, String str2) {
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k)));
        long B0 = pa7.B0(pa7Var.k);
        long j = (M0 == null || M0.min) ? 0L : M0.access_hash;
        vs7[] vs7VarArr = this.b;
        Integer num = (Integer) vs7VarArr[i].e.get(G1(pa7Var.k));
        return new rd4(B0, j, num != null ? num.intValue() : pa7Var.f1(), str, str2, i == 2 ? "search" : i == 1 ? "added" : "feed", (pd4) vs7VarArr[i].d.get(G1(pa7Var.k)), od4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 F1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(dv7.p2);
        c8Var.setOnClickListener(new ix5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final LinearLayout G0(int i, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(nwb.F8);
        int themedColor2 = getThemedColor(nwb.E8);
        int themedColor3 = getThemedColor(nwb.I5);
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 2) {
                return linearLayout;
            }
            boolean z = i2 == 0;
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            imageView.setImageResource(z ? R.drawable.msg_rate_up : R.drawable.msg_rate_down);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, k1f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            textView.setText(kh6.M0(z ? 2131747971 : 2131747964, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, k1f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = bm.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new oy2(z, runnable, runnable2, b));
            linearLayout.addView(linearLayout2, k1f.l(1.0f, 0, -1));
            i2++;
        }
    }

    @Override // bp6
    public final void H() {
        w0();
        ts1 ts1Var = this.x;
        if (ts1Var != null) {
            v1(ts1Var.getCurrentPosition());
        }
    }

    public final int H0(int i) {
        vs7 vs7Var = this.b[i];
        us7 us7Var = vs7Var.g;
        int i2 = -1;
        if (us7Var != null && us7Var.getChildCount() != 0) {
            int round = Math.round(O0(i));
            for (int i3 = 0; i3 < vs7Var.g.getChildCount(); i3++) {
                View childAt = vs7Var.g.getChildAt(i3);
                vs7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void H1(rd4 rd4Var) {
        this.b0.b();
        String i = od4.i(this.currentAccount);
        if (i != null) {
            od4.e.postRunnable(new hd4(i, rd4Var, (byte) 0));
        }
    }

    public final void I1(int i) {
        bt7 g0 = g0(i);
        if (g0 == null || this.h) {
            return;
        }
        int i2 = this.classGuid;
        yr7 yr7Var = new yr7(this, i, (byte) 1);
        if (g0.g || g0.h || !g0.c.isEmpty()) {
            return;
        }
        g0.g = true;
        TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
        tL_feed_getSponsoredMessages.for_you = g0.b;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
        int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new lg7(g0, yr7Var, (byte) 3));
        if (i2 != 0) {
            connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
        }
    }

    public final void J0() {
        if (xi7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        xi7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        this.x0 = this.V.b > 0.5f;
        vs7[] vs7VarArr = this.b;
        Y1(vs7VarArr[0]);
        Y1(vs7VarArr[1]);
    }

    public final void J1(int i) {
        TLRPC.Message message;
        if (i == 0 || i == 1) {
            vs7 vs7Var = this.b[i];
            ml7 messagesStorage = getMessagesStorage();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = vs7Var.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                if (obj instanceof pa7) {
                    i2++;
                    if (i2 > 300) {
                        break;
                    }
                    pa7 pa7Var = (pa7) obj;
                    ArrayList arrayList3 = (ArrayList) vs7Var.c.get(pa7Var);
                    if (arrayList3 == null || arrayList3.isEmpty()) {
                        TLRPC.Message message2 = pa7Var.k;
                        if (message2 != null) {
                            arrayList.add(message2);
                        }
                    } else {
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            pa7 pa7Var2 = (pa7) obj2;
                            if (pa7Var2 != null && (message = pa7Var2.k) != null) {
                                arrayList.add(message);
                            }
                        }
                    }
                }
            }
            TL_feed.FeedPosition feedPosition = vs7Var.G;
            TL_feed.FeedPosition feedPosition2 = vs7Var.H;
            messagesStorage.getClass();
            messagesStorage.a.b(new md7((Object) messagesStorage, i, (Object) new ArrayList(arrayList), (Object) feedPosition, (Object) feedPosition2, (byte) 23));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals(r4.e) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int K0() {
        if (!this.N) {
            ts1 ts1Var = this.x;
            int currentPosition = ts1Var != null ? ts1Var.getCurrentPosition() : 0;
            if (currentPosition == 0) {
                if (!this.f) {
                    if (R0(this.b[0]) && !this.c.isEmpty()) {
                        HashSet hashSet = this.d;
                        if (!hashSet.isEmpty()) {
                        }
                    }
                    if (this.p0 && !this.q0) {
                        return 3;
                    }
                }
                return 1;
            }
            if (currentPosition == 1 && this.i0 == 0 && this.m0 && T1() == 2 && !this.j0.equals(this.k0)) {
                return 2;
            }
        }
        return 0;
    }

    public final void K1(int i) {
        vs7 vs7Var;
        us7 us7Var;
        if (i >= 0) {
            vs7[] vs7VarArr = this.b;
            if (i >= vs7VarArr.length || (us7Var = (vs7Var = vs7VarArr[i]).g) == null) {
                return;
            }
            if (us7Var.g3.K0() < 2) {
                vs7Var.g.C0(0);
                return;
            }
            this.Y[i] = null;
            z17 z17Var = vs7Var.h;
            if (z17Var == null) {
                us7 us7Var2 = vs7Var.g;
                z17Var = new z17(us7Var2, us7Var2.g3);
                vs7Var.h = z17Var;
                z17Var.n = new wr7(this);
                z17Var.r = new ny3(this, (byte) 1);
            }
            z17Var.o(1);
            vs7Var.h.n(0, 0, false, false);
        }
    }

    public final void L0(int i, pa7 pa7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k)));
        if (TextUtils.isEmpty(we2.K(M0, false))) {
            sb = null;
        } else {
            String K = we2.K(getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k))), false);
            String k = k10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (TextUtils.isEmpty(K)) {
                StringBuilder l = k10.l(k, "c/");
                l.append(-pa7.B0(pa7Var.k));
                l.append("/");
                l.append(pa7Var.f1());
                sb = l.toString();
            } else {
                StringBuilder p = js8.p(k, K, "/");
                p.append(pa7Var.f1());
                sb = p.toString();
            }
        }
        nma nmaVar = new nma(getParentActivity(), arrayList, null, we2.V(M0), sb, false, this.resourceProvider);
        nmaVar.j2 = new jq((Object) this, i, (Object) pa7Var, (byte) 10);
        showDialog(nmaVar);
    }

    public final void L1(String str) {
        if (str.equals(this.R)) {
            return;
        }
        this.R = str;
        vs7[] vs7VarArr = this.b;
        vs7 vs7Var = vs7VarArr[2];
        zr7 zr7Var = this.S;
        if (zr7Var != null) {
            bm.r(zr7Var);
        }
        this.S = null;
        vs7Var.a.clear();
        vs7Var.b.clear();
        vs7Var.c.clear();
        vs7Var.d.clear();
        t0(2);
        vs7Var.e.clear();
        vs7Var.p = null;
        vs7Var.t = false;
        vs7Var.v = false;
        vs7Var.u = false;
        vs7Var.w = false;
        Y1(vs7Var);
        byte b = 1;
        boolean z = this.N && !TextUtils.isEmpty(this.R);
        if (this.O != z) {
            this.O = z;
            us7 us7Var = vs7VarArr[2].g;
            k0(this.x, !z);
            k0(us7Var, z);
            if (z) {
                us7Var.z0(0);
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
            duration.addUpdateListener(new cs7(this, (byte) 1));
            duration.start();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zr7 zr7Var2 = new zr7(this, b);
        this.S = zr7Var2;
        bm.g3(zr7Var2, 500L);
    }

    public final int M0() {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + (xtaVar.getOccupyStatusBar() ? bm.m : 0);
    }

    public final float M1(int i) {
        us7 us7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (us7Var = this.b[i].g) == null || us7Var.getChildCount() == 0) {
            return 0.0f;
        }
        return (us7Var.g3.K0() > 0 || (m = us7Var.g3.m(0)) == null || (us7Var.W1 && m.getTranslationY() == 0.0f)) ? M : Math.max(0.0f, Math.min(M, us7Var.getPaddingTop() - m.getY()));
    }

    public final int N0(int i) {
        int M = bm.M((K0() != 0 ? 60 : 0) + 72) + this.H;
        return i == 2 ? Math.max(M, this.P) : M;
    }

    public final void N1(int i, pa7 pa7Var, boolean z) {
        H1(F0(i, pa7Var, z ? "feed.likePost" : "feed.dislikePost", null));
        if (z) {
            lu2.u(null, 2131747970, m41.b0(this), R.raw.news_thumb_up, 36);
            return;
        }
        qt7.m(this.currentAccount, -pa7.B0(pa7Var.k), new as7(this, (byte) 4), true);
        vs7 vs7Var = this.b[i];
        if (vs7Var.a.remove(pa7Var)) {
            vs7Var.c.remove(pa7Var);
            Y1(vs7Var);
        }
        lu2.u(null, 2131747963, m41.b0(this), R.raw.news_thumb_down, 36);
    }

    public final float O0(int i) {
        return Math.max(M0(), ((bm.M(48.0f) + (M0() - bm.M(9.0f))) - bm.M(4.0f)) - M1(i));
    }

    public final void O1(boolean z, boolean z2) {
        vs7[] vs7VarArr;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            a2(true);
            xi7.e1().edit().putBoolean("news_expanded", z).apply();
            Q0();
            int i = 0;
            while (true) {
                vs7VarArr = this.b;
                if (i >= vs7VarArr.length) {
                    break;
                }
                rs7[] rs7VarArr = this.Y;
                if (z2) {
                    rs7 rs7Var = rs7VarArr[i];
                    if (rs7Var != null) {
                        rs7Var.d = false;
                    }
                } else {
                    rs7VarArr[i] = u0(i);
                }
                i++;
            }
            float f = z ? 1.0f : 0.0f;
            Iterator it = this.W.values().iterator();
            while (it.hasNext()) {
                ((ws7) it.next()).a(f);
            }
            this.V.a(f);
            if (xi7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) || this.w0) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                Y1(vs7VarArr[i2]);
            }
        }
    }

    public final int P0() {
        xta xtaVar = this.simpleActionBar;
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + ((xtaVar == null || !xtaVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final void P1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof cp6) {
                    ((cp6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override // pad
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        Z1(false);
    }

    public final void Q0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void Q1(boolean z) {
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            L1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new cs7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(t63.h);
        this.G.start();
        b2(0, true);
        b2(1, true);
        Z1(true);
    }

    public final void R1(zb4 zb4Var) {
        final at7 ad = zb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final wz5 L = wz5.L(this, zb4Var);
                wz5 M = L.M();
                c8 c8Var = null;
                final byte b = 0;
                M.b(R.drawable.msg_arrow_back, kh6.M0(2131753741, null), new zo1(L, b), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(R.drawable.msg_link2, str2, new Runnable(this) { // from class: is7
                        public final /* synthetic */ zs7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            at7 at7Var = ad;
                            wz5 wz5Var = L;
                            zs7 zs7Var = this.b;
                            switch (b2) {
                                case 0:
                                    wz5Var.v();
                                    zs7Var.z1(at7Var);
                                    break;
                                default:
                                    zs7Var.m1(wz5Var, at7Var);
                                    break;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        an textView = c8Var2.getTextView();
                        textView.setMaxWidth(bm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(R.drawable.msg_channel, str3, new js7(this, ad, b), false);
                }
                String str4 = ad.h;
                final byte b2 = 1;
                if (str4 != null) {
                    M.b(R.drawable.msg_info, str4, new js7(this, ad, b2), false);
                }
                L.b(R.drawable.msg_channel, kh6.M0(2131744838, null), new k20(L, M, (byte) 6), false);
                L.k();
                L.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new js7(this, ad, (byte) 2), false);
                L.b(R.drawable.msg_info, kh6.M0(2131754939, null), new zr7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(R.drawable.msg_block2, kh6.M0(2131745894, null), new Runnable(this) { // from class: is7
                        public final /* synthetic */ zs7 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            at7 at7Var = ad;
                            wz5 wz5Var = L;
                            zs7 zs7Var = this.b;
                            switch (b22) {
                                case 0:
                                    wz5Var.v();
                                    zs7Var.z1(at7Var);
                                    break;
                                default:
                                    zs7Var.m1(wz5Var, at7Var);
                                    break;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i = 0; i < linearLayout.getChildCount(); i++) {
                        if (linearLayout.getChildAt(i) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i);
                        }
                    }
                    if (c8Var != null) {
                        c8Var.n(12, true, c8Var == c8Var3);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = bm.M(16.0f) + bm.M(8.0f) + (bm.M(48.0f) * (tL_sponsoredMessage.can_report ? (byte) 4 : (byte) 3));
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int M0 = M0() + iArr[1];
                int M3 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int height = (this.fragmentView.getRootView().getHeight() - M0) - M3;
                int width = zb4Var.getWidth();
                int height2 = zb4Var.getHeight();
                float M4 = width - bm.M(16.0f);
                float f = width;
                float w = j07.w((height - M2) - bm.M(16.0f), height2, M4 / f, 0.3f);
                float M5 = bm.M(22.0f) / w;
                Q0();
                L.Z(new ss7(M5, w, getThemedColor(nwb.d6)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = w;
                L.a0 = true;
                L.W = M0;
                L.X = M3;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override // pad
    public final View S() {
        return this.fragmentView;
    }

    public final void S1() {
        xta xtaVar;
        View backButton;
        us7 us7Var;
        if (this.h || !(this.fragmentView instanceof FrameLayout) || (xtaVar = this.simpleActionBar) == null || (backButton = xtaVar.getBackButton()) == null || backButton.getVisibility() != 0 || !backButton.isAttachedToWindow()) {
            return;
        }
        yl5 yl5Var = this.z0;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        yl5 yl5Var2 = new yl5(getParentActivity(), 1);
        yl5Var2.q(true);
        yl5Var2.d = 3500L;
        yl5Var2.U = true;
        yl5Var2.e = true;
        yl5Var2.r(12.0f);
        yl5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
        yl5Var2.v(14.0f);
        yl5Var2.g1 = bm.O(16.0f);
        yl5Var2.E = bm.O(7.0f);
        yl5Var2.F = bm.O(6.0f);
        yl5Var2.h1 = bm.O(2.5f);
        yl5Var2.i1 = bm.O(4.0f);
        this.z0 = yl5Var2;
        yl5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
        ts1 ts1Var = this.x;
        vs7 vs7Var = this.b[ts1Var != null ? ts1Var.getCurrentPosition() : 0];
        if (Build.VERSION.SDK_INT < 31 || (us7Var = vs7Var.g) == null) {
            yl5Var2.l(getBaseSimpleGlass().c);
        } else {
            yl5Var2.V0 = us7Var;
            yl5Var2.invalidate();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747948, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append('\n').append((CharSequence) kh6.M0(2131747947, null));
        yl5Var2.u(spannableStringBuilder);
        yl5Var2.r0 = new sk7(this, yl5Var2, (byte) 9);
        ((FrameLayout) this.fragmentView).addView(yl5Var2, k1f.e(-1, dv7.f2, 55));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        backButton.getLocationInWindow(iArr);
        this.fragmentView.getLocationInWindow(iArr2);
        float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
        float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
        yl5Var2.p(0.0f, scaleX - yl5Var2.getPaddingLeft());
        yl5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
        yl5Var2.w();
    }

    public final wm0 T0(boolean z) {
        wm0 wm0Var = new wm0(this.resourceProvider);
        wm0Var.e = new w47((byte) 29);
        wm0Var.d(285212672, 117440511);
        wm0Var.c(TLObject.FLAG_29, 301989887);
        wm0Var.b(TLObject.FLAG_29, 83886079);
        float O = bm.O(z ? 1.75f : 2.667f);
        float O2 = bm.O(z ? 0.6f : 0.85f);
        wm0Var.n = O;
        wm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        wm0Var.f = O3;
        wm0Var.h = O4;
        return wm0Var;
    }

    public final int T1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (xi7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) || qt7.b(this.currentAccount) <= 0) {
            return (xi7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || qt7.d(this.currentAccount).isEmpty()) ? 0 : 2;
        }
        return 1;
    }

    public final HashSet U1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof pa7) {
                long B0 = pa7.B0(((pa7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && qt7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void V0() {
        wb wbVar = this.C0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        this.C0.setVisibility(8);
        this.C0.setBackground(null);
        P1(true);
    }

    public final void V1(int i) {
        us7 us7Var;
        if (this.h || this.N) {
            return;
        }
        if (i == 0 || i == 1) {
            ts1 ts1Var = this.x;
            if (ts1Var == null || ts1Var.getCurrentPosition() == i) {
                vs7 vs7Var = this.b[i];
                HashSet hashSet = vs7Var.f;
                if (hashSet.isEmpty() || (us7Var = vs7Var.g) == null || us7Var.getChildCount() == 0) {
                    return;
                }
                us7 us7Var2 = vs7Var.g;
                int round = Math.round(O0(i));
                int height = us7Var2.getHeight() - us7Var2.getPaddingBottom();
                View m = us7Var2.g3.m(0);
                if (m == null || m.getTop() < round - bm.M(1.0f)) {
                    int i2 = -1;
                    if (us7Var2.canScrollVertically(-1)) {
                        for (int i3 = 0; i3 < us7Var2.getChildCount(); i3++) {
                            View childAt = us7Var2.getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                i2 = S;
                            }
                        }
                        if (i2 >= 0) {
                            HashSet hashSet2 = new HashSet();
                            for (int i4 = 0; i4 < i2; i4++) {
                                sgc G = us7Var2.h3.G(i4);
                                if (G != null) {
                                    Object obj = G.H;
                                    if (obj instanceof pa7) {
                                        String G1 = G1(((pa7) obj).k);
                                        if (hashSet.contains(G1)) {
                                            hashSet2.add(G1);
                                        }
                                    }
                                }
                            }
                            hashSet.retainAll(hashSet2);
                            return;
                        }
                        return;
                    }
                }
                hashSet.clear();
            }
        }
    }

    public final boolean W0(int i) {
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return false;
        }
        vs7 vs7Var = this.b[i];
        if ((i != 2 && !vs7Var.B) || !vs7Var.a.isEmpty()) {
            return false;
        }
        if (i == 2 || !vs7Var.x) {
            return vs7Var.s || !vs7Var.t;
        }
        return false;
    }

    public final void W1(int i) {
        vs7 vs7Var;
        us7 us7Var;
        fu7 fu7Var;
        if (i != 0 || !fu7.f(this.currentAccount) || (us7Var = (vs7Var = this.b[i]).g) == null || us7Var.h3 == null) {
            return;
        }
        int K0 = us7Var.g3.K0();
        int M0 = vs7Var.g.g3.M0();
        if (K0 >= 0) {
            int size = vs7Var.g.h3.E.size();
            while (true) {
                fu7Var = this.o0;
                byte b = 1;
                if (K0 > M0 || K0 >= size) {
                    break;
                }
                sgc G = vs7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof pa7) {
                        TLRPC.Message message = ((pa7) obj).k;
                        int i2 = fu7Var.a;
                        if (fu7.d(message) && fu7.f(i2) && !fu7Var.l) {
                            du7.b(i2).c(new au7(fu7Var, message, b));
                        }
                    }
                }
                K0++;
            }
            byte b2 = 0;
            int i3 = 0;
            for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                sgc G2 = vs7Var.g.h3.G(i4);
                if (G2 != null) {
                    Object obj2 = G2.H;
                    if (obj2 instanceof pa7) {
                        TLRPC.Message message2 = ((pa7) obj2).k;
                        int i5 = fu7Var.a;
                        if (fu7.d(message2) && fu7.f(i5) && !fu7Var.l) {
                            String g = fu7.g(message2);
                            if (!fu7Var.c.containsKey(g) && !fu7Var.d.containsKey(g)) {
                                du7.b(i5).c(new au7(fu7Var, message2, b2));
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e, bp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!a1(z)) {
            vs7[] vs7VarArr = this.b;
            int length = vs7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    us7 us7Var = vs7VarArr[i].g;
                    if (js8.A(us7Var) && us7Var.v3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        ts1 ts1Var = this.x;
                        if (ts1Var != null && this.simpleActionBar != null && !ts1Var.q()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + r0[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean X0() {
        if (this.V.b()) {
            return true;
        }
        Iterator it = this.W.values().iterator();
        while (it.hasNext()) {
            if (((ws7) it.next()).b()) {
                return true;
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            if (((ws7) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public final void Y1(vs7 vs7Var) {
        us7 us7Var = vs7Var.g;
        if (us7Var != null) {
            us7Var.h3.O(true);
        }
        if (vs7Var.g == null || !fu7.f(this.currentAccount)) {
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            vs7[] vs7VarArr = this.b;
            if (i >= vs7VarArr.length) {
                i = -1;
                break;
            } else if (vs7VarArr[i] == vs7Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            vs7Var.g.post(new yr7(this, i, b));
        }
    }

    public final boolean Z0(int i, pa7 pa7Var) {
        ws7 ws7Var = (ws7) this.W.get(C1(i, pa7Var));
        return (ws7Var != null ? ws7Var.b : this.V.b) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r12.I.getVisibility() != (r0 ? 0 : 8)) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z1(boolean z) {
        int N0;
        int K0;
        boolean z2 = K0() != 0;
        if (this.I != null) {
            Boolean bool = this.K;
            boolean z3 = bool == null || bool.booleanValue() != z2;
            if (!z3) {
                if (!z) {
                }
                this.I.setEnabled((z2 || this.f) ? false : true);
                this.J.setLoading(this.f);
                K0 = K0();
                if (K0 != 0) {
                    this.l0 = K0;
                }
                int i = this.l0;
                int size = (i != 2 ? this.j0 : i == 3 ? this.r0 : this.d).size();
                int i2 = this.l0;
                String M0 = kh6.M0((i2 != 2 || i2 == 3) ? 2131747935 : 2131747959, null);
                this.J.i(M0, z, true);
                this.J.c(size, z);
                this.I.setContentDescription(M0 + ", " + size);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams.bottomMargin = bm.M(72.0f) + this.H;
                this.I.setLayoutParams(layoutParams);
            }
            this.K = Boolean.valueOf(z2);
            this.I.animate().cancel();
            if (z && z3) {
                mz8 mz8Var = this.I;
                if (z2) {
                    if (mz8Var.getVisibility() != 0) {
                        this.I.setAlpha(0.0f);
                        this.I.setScaleX(0.7f);
                        this.I.setScaleY(0.7f);
                        this.I.setTranslationY(bm.M(10.0f));
                    }
                    this.I.setVisibility(0);
                    this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t63.h).withEndAction(null).start();
                } else {
                    mz8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(bm.M(10.0f)).setDuration(320L).setInterpolator(t63.h).withEndAction(new zr7(this, (byte) 18)).start();
                }
            } else {
                this.I.setAlpha(z2 ? 1.0f : 0.0f);
                this.I.setScaleX(z2 ? 1.0f : 0.7f);
                this.I.setScaleY(z2 ? 1.0f : 0.7f);
                this.I.setTranslationY(z2 ? 0.0f : bm.M(10.0f));
                this.I.setVisibility(z2 ? 0 : 8);
            }
            this.I.setEnabled((z2 || this.f) ? false : true);
            this.J.setLoading(this.f);
            K0 = K0();
            if (K0 != 0) {
            }
            int i3 = this.l0;
            int size2 = (i3 != 2 ? this.j0 : i3 == 3 ? this.r0 : this.d).size();
            int i22 = this.l0;
            String M02 = kh6.M0((i22 != 2 || i22 == 3) ? 2131747935 : 2131747959, null);
            this.J.i(M02, z, true);
            this.J.c(size2, z);
            this.I.setContentDescription(M02 + ", " + size2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.bottomMargin = bm.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams2);
        }
        int i4 = 0;
        while (true) {
            vs7[] vs7VarArr = this.b;
            if (i4 >= vs7VarArr.length) {
                return;
            }
            vs7 vs7Var = vs7VarArr[i4];
            if (vs7Var.g != null && vs7Var.g.getPaddingBottom() != (N0 = N0(i4))) {
                us7 us7Var = vs7Var.g;
                us7Var.setPadding(0, us7Var.getPaddingTop(), 0, N0);
                ViewGroup viewGroup = vs7Var.p;
                if (viewGroup != null) {
                    viewGroup.requestLayout();
                }
            }
            i4++;
        }
    }

    public final boolean a1(boolean z) {
        us7 us7Var;
        vs7 vs7Var;
        if (kh6.a0 != z) {
            return false;
        }
        boolean z2 = this.O;
        vs7[] vs7VarArr = this.b;
        if (z2) {
            vs7Var = vs7VarArr[2];
        } else {
            ts1 ts1Var = this.x;
            if (ts1Var == null) {
                us7Var = null;
                return js8.A(us7Var) && us7Var.p3;
            }
            vs7Var = vs7VarArr[ts1Var.getCurrentPosition()];
        }
        us7Var = vs7Var.g;
        if (js8.A(us7Var)) {
            return false;
        }
    }

    public final void a2(boolean z) {
        eua euaVar = this.M;
        if (euaVar != null) {
            euaVar.setContentDescription(kh6.M0(this.U ? 2131747977 : 2131747974, null));
            la9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                ia9 ia9Var = new ia9(R.raw.media_shrink, bm.M(24.0f), bm.M(24.0f));
                ia9Var.N(iconView);
                ia9Var.F(true);
                ia9Var.h = true;
                ia9Var.G(0);
                this.t0 = ia9Var;
                ia9 ia9Var2 = new ia9(R.raw.media_enlarge, bm.M(24.0f), bm.M(24.0f));
                ia9Var2.N(iconView);
                ia9Var2.F(true);
                ia9Var2.h = true;
                ia9Var2.G(0);
                this.u0 = ia9Var2;
            }
            ia9 ia9Var3 = this.U ? this.u0 : this.t0;
            if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
                ia9Var3.stop();
                ia9Var3.J(ia9Var3.e[0] - 1, false, false);
                iconView.setImageDrawable(ia9Var3);
            } else {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(ia9Var3);
                ia9Var3.start();
            }
        }
    }

    public final /* synthetic */ void b1(us7 us7Var) {
        this.n0 = null;
        if (this.b[1].g != us7Var) {
            return;
        }
        us7Var.h3.O(false);
        us7Var.z0(0);
        us7Var.setTranslationY(bm.M(12.0f));
        us7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(int i, boolean z) {
        String str;
        boolean z2;
        Boolean bool;
        int H0;
        int H02;
        if (i != 0 && i != 1) {
            return;
        }
        vs7 vs7Var = this.b[i];
        xs7 xs7Var = vs7Var.k;
        HashSet hashSet = vs7Var.f;
        if (xs7Var == null) {
            return;
        }
        if (!this.N) {
            if (i == 0) {
                if (!hashSet.isEmpty() && vs7Var.g != null && (H02 = H0(0)) > 0) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < H02; i3++) {
                        sgc G = vs7Var.g.h3.G(i3);
                        if (G != null) {
                            Object obj = G.H;
                            if ((obj instanceof pa7) && hashSet.contains(G1(((pa7) obj).k))) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = kh6.M0(2131747966, null);
                    }
                }
            } else if (vs7Var.E) {
                str = kh6.M0(2131747966, null);
            } else if (vs7Var.g != null && (H0 = H0(1)) > 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < H0; i5++) {
                    sgc G2 = vs7Var.g.h3.G(i5);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof pa7) {
                            TLRPC.Message message = ((pa7) obj2).k;
                            if (vs7Var.H != null) {
                                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                                feedPosition.date = message.date;
                                feedPosition.id = message.id;
                                if (!Y0(feedPosition, vs7Var.H)) {
                                }
                                i4++;
                            } else {
                                if (!hashSet.contains(G1(message))) {
                                }
                                i4++;
                            }
                        }
                    }
                }
                if (i4 > 0) {
                    str = kh6.a0(null, null, 2131747965, Integer.valueOf(i4));
                }
            }
            z2 = str != null;
            if (z2) {
                TextView textView = vs7Var.n;
                if (textView != null && !TextUtils.equals(textView.getText(), str)) {
                    vs7Var.n.setText(str);
                    xs7 xs7Var2 = vs7Var.k;
                    if (xs7Var2.isInLayout()) {
                        xs7Var2.post(new o97(xs7Var2, (byte) 14));
                    }
                }
                vs7Var.k.setContentDescription(str);
            }
            bool = vs7Var.o;
            if (bool == null && bool.booleanValue() == z2) {
                return;
            }
            vs7Var.o = Boolean.valueOf(z2);
            vs7Var.k.animate().cancel();
            xs7 xs7Var3 = vs7Var.k;
            if (z) {
                xs7Var3.setAlpha(z2 ? 1.0f : 0.0f);
                vs7Var.k.setScaleX(z2 ? 1.0f : 0.7f);
                vs7Var.k.setScaleY(z2 ? 1.0f : 0.7f);
                vs7Var.k.setTranslationY(z2 ? 0.0f : -bm.M(10.0f));
                vs7Var.k.setVisibility(z2 ? 0 : 4);
                return;
            }
            if (!z2) {
                xs7Var3.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(-bm.M(10.0f)).setDuration(320L).setInterpolator(t63.h).withEndAction(new o97(vs7Var, (byte) 16)).start();
                return;
            }
            if (xs7Var3.getVisibility() != 0) {
                vs7Var.k.setAlpha(0.0f);
                vs7Var.k.setScaleX(0.7f);
                vs7Var.k.setScaleY(0.7f);
                vs7Var.k.setTranslationY(-bm.M(10.0f));
            }
            vs7Var.k.setVisibility(0);
            vs7Var.k.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t63.h).withEndAction(null).start();
            return;
        }
        str = null;
        if (str != null) {
        }
        if (z2) {
        }
        bool = vs7Var.o;
        if (bool == null) {
        }
        vs7Var.o = Boolean.valueOf(z2);
        vs7Var.k.animate().cancel();
        xs7 xs7Var32 = vs7Var.k;
        if (z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0390, code lost:
    
        if (r7.booleanValue() != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04ff, code lost:
    
        if (r29 != 2) goto L224;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(int i, vs7 vs7Var, Context context, ArrayList arrayList) {
        boolean z;
        dd4 dd4Var;
        dd4 dd4Var2;
        dd4 dd4Var3;
        dd4 dd4Var4;
        int i2;
        HashSet hashSet;
        boolean z2;
        HashSet hashSet2;
        int i3;
        boolean z3;
        dd4 dd4Var5;
        String str;
        if (i == 2 && TextUtils.isEmpty(this.R)) {
            return;
        }
        bt7 g0 = g0(i);
        boolean z4 = g0 != null;
        HashMap hashMap = new HashMap();
        if (g0 != null) {
            ArrayList arrayList2 = g0.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                at7 at7Var = (at7) obj;
                if (!at7Var.j && (str = at7Var.i) != null) {
                    hashMap.put(str, at7Var);
                }
            }
        }
        yb4 yb4Var = new yb4();
        yb4Var.a = z4;
        yb4Var.c = apd.c[0];
        yb4Var.d = false;
        yb4Var.b = (byte) 4;
        boolean z5 = S0(vs7Var) && !W0(i);
        if (i == 1 && z5) {
            int T1 = T1();
            if (T1 == 0) {
                z = z4;
                dd4Var = null;
            } else {
                if (T1 == 1) {
                    dd4Var = new dd4("news_sources", "archive");
                    int max = Math.max(1, qt7.b(this.currentAccount));
                    dd4Var.c = kh6.G(max, "NewsSourcesArchive", Integer.valueOf(max));
                    zc4 zc4Var = new zc4(new zr7(this, (byte) 15), kh6.M0(2131747933, null), true);
                    ArrayList arrayList3 = dd4Var.l;
                    arrayList3.add(zc4Var);
                    arrayList3.add(new zc4(new zr7(this, (byte) 16), kh6.M0(2131747934, null), false));
                    z = z4;
                } else {
                    dd4Var = new dd4("news_sources", "folders");
                    dd4Var.c = kh6.M0(2131747936, null);
                    ArrayList d = qt7.d(this.currentAccount);
                    boolean z6 = this.m0;
                    HashSet hashSet3 = this.j0;
                    if (!z6) {
                        this.m0 = true;
                        hashSet3.clear();
                        if (xi7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false)) {
                            hashSet3.addAll(new HashSet(qt7.e(this.currentAccount).b));
                        }
                        HashSet hashSet4 = this.k0;
                        hashSet4.clear();
                        hashSet4.addAll(hashSet3);
                    }
                    int size2 = d.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = d.get(i5);
                        i5++;
                        di7 di7Var = (di7) obj2;
                        ArrayList arrayList4 = d;
                        int i6 = size2;
                        boolean z7 = z4;
                        dd4Var.i.add(new bd4(di7Var.b, String.valueOf(di7Var.a), null));
                        if (hashSet3.contains(Integer.valueOf(di7Var.a))) {
                            dd4Var.j.add(String.valueOf(di7Var.a));
                        }
                        d = arrayList4;
                        size2 = i6;
                        z4 = z7;
                    }
                    z = z4;
                    dd4Var.k = new as7(this, (byte) 5);
                }
                if (this.i0 != 0) {
                    dd4Var.m = new zr7(this, (byte) 17);
                }
            }
        } else {
            z = z4;
            dd4Var = null;
        }
        if (dd4Var != null) {
            arrayList.add(cd4.i(dd4Var));
        }
        if (!z5 || i == 2 || (xi7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0)) {
            dd4Var2 = null;
        } else {
            boolean z8 = this.w0 ? this.x0 : this.V.b > 0.5f;
            dd4Var2 = new dd4("news_pinch", "hint");
            dd4Var2.c = kh6.M0(z8 ? 2131747962 : 2131747961, null);
            dd4Var2.g = "pinch";
            dd4Var2.f = Boolean.valueOf(!z8);
            dd4Var2.e = new ls7(this, z8);
            dd4Var2.h = new zr7(this, (byte) 8);
            if (this.w0) {
                dd4Var2.m = new zr7(this, (byte) 10);
            }
        }
        if (dd4Var2 != null && this.y0 < 0) {
            this.y0 = this.U ? 1 : 2;
        }
        HashMap hashMap2 = i == 1 ? new HashMap() : null;
        HashSet hashSet5 = i == 0 ? new HashSet(new ArrayList(qt7.e(this.currentAccount).g)) : null;
        if (i == 0 && z5 && ((!xi7.s1(this.currentAccount).a4.getBoolean("news_tr_answered", false) || this.q0) && (this.q0 || getUserConfig().p()))) {
            dd4Var4 = new dd4("news_translate", !this.p0 ? "ask" : "languages");
            if (this.p0) {
                dd4Var3 = dd4Var2;
                dd4Var4.c = kh6.M0(2131747927, null);
                h0(dd4Var4, this.currentAccount, this.r0);
                dd4Var4.k = new as7(this, (byte) 3);
            } else {
                String l = fu7.l(this.currentAccount);
                String A0 = dcc.A0(dcc.F0(l, null, null, true));
                if (A0 != null) {
                    l = A0;
                }
                dd4Var4.c = kh6.a0(null, null, 2131747929, l);
                dd4Var3 = dd4Var2;
                zc4 zc4Var2 = new zc4(new zr7(this, (byte) 11), kh6.M0(2131747926, null), true);
                ArrayList arrayList5 = dd4Var4.l;
                arrayList5.add(zc4Var2);
                arrayList5.add(new zc4(new zr7(this, (byte) 12), kh6.M0(2131747930, null), false));
            }
            if (this.q0) {
                dd4Var4.m = new zr7(this, (byte) 13);
            }
        } else {
            dd4Var3 = dd4Var2;
            dd4Var4 = null;
        }
        ArrayList arrayList6 = vs7Var.a;
        int size3 = arrayList6.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList6.get(i8);
            i8++;
            ArrayList arrayList7 = arrayList6;
            if (obj3 instanceof pa7) {
                pa7 pa7Var = (pa7) obj3;
                if (hashSet5 != null) {
                    i3 = size3;
                    if (hashSet5.contains(Long.valueOf(-pa7.B0(pa7Var.k)))) {
                        arrayList6 = arrayList7;
                        size3 = i3;
                    }
                } else {
                    i3 = size3;
                }
                if (dd4Var3 != null && i7 == this.y0) {
                    arrayList.add(cd4.i(dd4Var3));
                    dd4Var3 = null;
                }
                if (dd4Var4 != null && i7 == 3) {
                    arrayList.add(cd4.i(dd4Var4));
                    dd4Var4 = null;
                }
                if (hashMap2 != null) {
                    HashSet hashSet6 = this.n0;
                    TLRPC.Message message = pa7Var.k;
                    if (hashSet6 == null) {
                        Boolean bool = (Boolean) hashMap2.get(Long.valueOf(pa7.B0(message)));
                        if (bool == null) {
                            Long valueOf = Long.valueOf(pa7.B0(pa7Var.k));
                            hashSet2 = hashSet5;
                            z3 = z5;
                            dd4Var5 = dd4Var4;
                            Boolean valueOf2 = Boolean.valueOf(qt7.h(this.currentAccount, pa7.B0(pa7Var.k)));
                            hashMap2.put(valueOf, valueOf2);
                            bool = valueOf2;
                        } else {
                            hashSet2 = hashSet5;
                            z3 = z5;
                            dd4Var5 = dd4Var4;
                        }
                    } else if (hashSet6.contains(Long.valueOf(pa7.B0(message)))) {
                        hashSet2 = hashSet5;
                        z3 = z5;
                        dd4Var5 = dd4Var4;
                    }
                    dd4Var4 = dd4Var5;
                }
                hashSet2 = hashSet5;
                z3 = z5;
                dd4Var5 = dd4Var4;
                ArrayList arrayList8 = (ArrayList) vs7Var.c.get(pa7Var);
                int i9 = jc4.b;
                sgc L = sgc.L(jc4.class);
                L.H = pa7Var;
                L.I = arrayList8 == null ? null : new ArrayList(arrayList8);
                L.d = pa7Var.f1();
                L.C = pa7.B0(pa7Var.k);
                arrayList.add(L);
                i7++;
                at7 at7Var2 = (!z || hashMap.isEmpty()) ? null : (at7) hashMap.get(G1(pa7Var.k));
                if (at7Var2 != null) {
                    int i10 = vb4.b;
                    sgc L2 = sgc.L(vb4.class);
                    L2.H = at7Var2;
                    L2.I = yb4Var;
                    L2.d = (int) (-(at7Var2.a + 1000));
                    arrayList.add(L2);
                }
                dd4Var4 = dd4Var5;
            } else {
                hashSet2 = hashSet5;
                i3 = size3;
                z3 = z5;
                ArrayList arrayList9 = this.c;
                if (!arrayList9.isEmpty()) {
                    ArrayList j = qt7.j(arrayList9);
                    as7 as7Var = new as7(this, (byte) 2);
                    int i11 = ac4.b;
                    sgc L3 = sgc.L(ac4.class);
                    L3.H = new bc4(j, this.d, as7Var);
                    arrayList.add(L3);
                } else if (this.r) {
                    arrayList.add(sgc.e(-2, kh6.M0(2131745715, null)));
                }
            }
            arrayList6 = arrayList7;
            size3 = i3;
            hashSet5 = hashSet2;
            z5 = z3;
        }
        boolean z9 = z5;
        if (W0(i)) {
            if (vs7Var.q == null) {
                bo4 bo4Var = new bo4(context, this.resourceProvider);
                vs7Var.q = bo4Var;
                bo4Var.setViewType(39);
                z2 = false;
                vs7Var.q.setIsSingleCell(false);
            } else {
                z2 = false;
            }
            arrayList.add(sgc.r(vs7Var.q, z2));
        } else if ((i == 2 || (!vs7Var.x && vs7Var.B)) && (vs7Var.s || !vs7Var.t)) {
            arrayList.add(sgc.q(-10, 39));
        } else if (vs7Var.v) {
            ViewGroup viewGroup = vs7Var.p;
            if (viewGroup == null) {
                viewGroup = i == 2 ? A0(context) : z0(context, vs7Var.r);
                vs7Var.p = viewGroup;
            }
            arrayList.add(sgc.r(viewGroup, true));
        } else {
            if (i == 1 && z9 && !vs7Var.s && vs7Var.t) {
                int size4 = arrayList.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (((sgc) obj4).H instanceof pa7) {
                    }
                }
                ViewGroup viewGroup2 = vs7Var.p;
                if (viewGroup2 == null) {
                    viewGroup2 = z0(context, vs7Var.r);
                    vs7Var.p = viewGroup2;
                }
                sgc sgcVar = new sgc(-1);
                sgcVar.c = viewGroup2;
                sgcVar.A = -2;
                arrayList.add(sgcVar);
            }
            if (!vs7Var.s && vs7Var.t) {
                if (!arrayList.isEmpty()) {
                    i2 = vs7Var.u ? 2 : 2;
                }
                if (vs7Var.p == null) {
                    vs7Var.p = i == i2 ? A0(context) : z0(context, vs7Var.r);
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(sgc.r(vs7Var.p, true));
                } else {
                    ((sgc) k10.g(1, arrayList)).j = true;
                    ViewGroup viewGroup3 = vs7Var.p;
                    sgc sgcVar2 = new sgc(-1);
                    sgcVar2.c = viewGroup3;
                    sgcVar2.A = -2;
                    arrayList.add(sgcVar2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((sgc) k10.g(1, arrayList)).j = true;
        }
        if (i == 0) {
            HashSet hashSet7 = new HashSet();
            int size5 = arrayList.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList.get(i13);
                i13++;
                Object obj6 = ((sgc) obj5).H;
                if (obj6 instanceof pa7) {
                    hashSet7.add(fu7.g(((pa7) obj6).k));
                }
            }
            fu7 fu7Var = this.o0;
            HashSet hashSet8 = fu7Var.e;
            ArrayList arrayList10 = fu7Var.g;
            int i14 = fu7Var.a;
            String l2 = fu7.l(i14);
            ArrayList arrayList11 = fu7Var.i;
            for (int size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                TLRPC.Message message2 = (TLRPC.Message) arrayList11.get(size6);
                if (!hashSet7.contains(fu7.g(message2))) {
                    arrayList11.remove(size6);
                    hashSet8.remove(fu7.a(message2, l2));
                    int i15 = fu7Var.k;
                    String str2 = message2.message;
                    fu7Var.k = i15 - (str2 == null ? 0 : str2.length());
                }
            }
            if (arrayList11.isEmpty()) {
                fu7Var.k = 0;
                o97 o97Var = fu7Var.j;
                if (o97Var != null) {
                    bm.r(o97Var);
                    fu7Var.j = null;
                }
            }
            for (int size7 = arrayList10.size() - 1; size7 >= 0; size7--) {
                bu7 bu7Var = (bu7) arrayList10.get(size7);
                int i16 = 0;
                while (true) {
                    ArrayList arrayList12 = bu7Var.a;
                    hashSet = bu7Var.c;
                    if (i16 >= arrayList12.size()) {
                        break;
                    }
                    String str3 = bu7Var.b[i16];
                    if (hashSet.contains(str3) && !hashSet7.contains(fu7.g((TLRPC.Message) bu7Var.a.get(i16)))) {
                        hashSet.remove(str3);
                        hashSet8.remove(str3);
                    }
                    i16++;
                }
                if (hashSet.isEmpty()) {
                    bu7Var.e = true;
                    arrayList10.remove(size7);
                    ConnectionsManager.getInstance(i14).cancelRequest(bu7Var.d, true);
                }
            }
        }
    }

    public final void c2(int i) {
        FrameLayout frameLayout;
        if ((i == 0 || i == 1) && (frameLayout = this.b[i].j) != null) {
            frameLayout.setTranslationY(O0(i) - bm.M(4.0f));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 11));
        dua E = this.simpleActionBar.E();
        this.T = E;
        byte b2 = 1;
        this.M = E.a(1, this.U ? R.drawable.news_compact : R.drawable.news_expanded);
        a2(false);
        this.simpleActionBar.setBackButtonImage(R.drawable.news_customize);
        this.simpleActionBar.setBackButtonContentDescription(kh6.M0(2131747958, null));
        i46 i46Var = new i46((byte) 6, context, this);
        wr7 wr7Var = new wr7(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, wr7Var);
        int i = nwb.d6;
        lxb.h(i, getResourceProvider(), i46Var);
        this.fragmentView = i46Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        ts1 ts1Var = new ts1((byte) 4, context, this);
        this.x = ts1Var;
        ts1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new jo0((byte) 3, context, this));
        i46Var.addView(this.x, k1f.e(-1, -1, dv7.D1));
        vs7[] vs7VarArr = this.b;
        vs7VarArr[2].g = B0(context, 2);
        vs7VarArr[2].g.setAlpha(0.0f);
        vs7VarArr[2].g.setVisibility(8);
        i46Var.addView(vs7VarArr[2].g, k1f.c(-1.0f, -1));
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        ts1 ts1Var2 = this.x;
        xta xtaVar = this.simpleActionBar;
        iwb iwbVar = this.resourceProvider;
        baseSimpleGlass.n = i46Var;
        baseSimpleGlass.o = ts1Var2;
        baseSimpleGlass.a.c(ts1Var2);
        baseSimpleGlass.l(i46Var, xtaVar, iwbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(T0(false));
        getBaseSimpleGlass().p = new mh0(this, i46Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        ps7 ps7Var = new ps7(this, context);
        this.L = ps7Var;
        ps7Var.setImportantForAccessibility(2);
        i46Var.addView(this.L, i46Var.indexOfChild(this.simpleActionBar), k1f.e(-1, 0, 48));
        ol3 ol3Var = new ol3(context, this.resourceProvider, b2);
        ol3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        ol3Var.setPivotX(0.0f);
        ol3Var.setPivotY(0.0f);
        String M0 = kh6.M0(2131745500, null);
        n7 n7Var = ol3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(kh6.M0(2131745500, null));
        qm0 c = getBaseSimpleGlass().c.c(ol3Var, null, false);
        c.q(T0(false));
        ol3Var.setupBlurredBackground(c);
        ol3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        ol3Var.setCloseButtonOnClickListener(new zr7(this, b));
        ol3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new sl6(this, (byte) 5));
        this.E = ol3Var;
        i46Var.addView(ol3Var, i46Var.indexOfChild(this.L), k1f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ns7 ns7Var = new ns7(context, this.resourceProvider);
        qm0 c2 = getBaseSimpleGlass().c.c(ns7Var, null, false);
        c2.q(T0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        ns7Var.setBlurredBackground(c2);
        ns7Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        ns7Var.setDelegate(new cv4(this));
        ns7Var.a(0, 0, kh6.M0(2131747973, null));
        ns7Var.a(1, 1, kh6.M0(2131754355, null));
        ns7Var.G.setItemAnimator(null);
        ns7Var.J.f();
        ns7Var.j(1.0f, 0);
        this.y = ns7Var;
        this.simpleActionBar.addView(ns7Var, k1f.e(-2, -2, 1));
        sm0 sm0Var = this.E0;
        if (sm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(i));
            sm0 sm0Var2 = new sm0(s45Var, s45Var, s45Var);
            this.E0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        mz8 mz8Var = new mz8(context);
        this.I = mz8Var;
        qm0 c3 = sm0Var.c(mz8Var, new jm0(i, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        w7f.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(kh6.M0(2131747959, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, k1f.e(-2, -1, 17));
        this.I.setOnClickListener(new xr7(this, b));
        i46Var.addView(this.I, k1f.e(-2, 60, 81));
        this.K = null;
        Z1(false);
        r1();
        setBulletinDelegate(new ez(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i2 = this.f0;
        if (currentPosition != i2) {
            this.g0 = true;
            this.x.setPosition(i2);
            this.g0 = false;
        }
        return i46Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d0, code lost:
    
        if (r2 >= r5.getPaddingTop()) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(int i, vs7 vs7Var, sgc sgcVar, View view, Float f, Float f2) {
        int i2 = 0;
        if (view instanceof zb4) {
            zb4 zb4Var = (zb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = zb4Var.Q;
            wb4 wb4Var = zb4Var.S;
            float f4 = wb4Var.i;
            wb4 wb4Var2 = zb4Var.T;
            float U1 = bm.U1(f4, wb4Var2.i, f3);
            float U12 = bm.U1(wb4Var.j, wb4Var2.j, f3);
            RectF rectF = zb4Var.y;
            rectF.set(U1 - bm.M(8.0f), U12 - bm.M(16.0f), U1 + zb4Var.b0 + bm.M(8.0f), U12 + bm.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i2 = 1;
            } else if (f3 > 0.5f && zb4Var.K.b != 4) {
                zb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!zb4Var.a() || zb4Var.K.b != 3 || !zb4Var.h0.contains(floatValue, floatValue2))) {
                    int i3 = 0;
                    while (true) {
                        RectF[] rectFArr = wb4Var2.e;
                        if (i3 >= rectFArr.length) {
                            break;
                        }
                        zb4.l(f3, rectF, wb4Var.e[i3], rectFArr[i3]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i2 = i3 + 10;
                            break;
                        }
                        i3++;
                    }
                } else {
                    i2 = 2;
                }
            }
            if (i2 == 1) {
                R1(zb4Var);
                return;
            }
            if (i2 == 1) {
                kj5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            }
            at7 ad = zb4Var.getAd();
            if (ad != null) {
                z1(ad);
                return;
            }
            return;
        }
        Object obj = sgcVar.H;
        int i4 = -1;
        if (!(obj instanceof pa7)) {
            int i5 = sgcVar.d;
            if (i5 == -1) {
                s1(i, vs7Var.y);
                return;
            } else {
                if (i5 == -2) {
                    r1();
                    return;
                }
                return;
            }
        }
        pa7 pa7Var = (pa7) obj;
        qc4 qc4Var = view instanceof qc4 ? (qc4) view : null;
        if (qc4Var != null) {
            float floatValue3 = f.floatValue();
            float floatValue4 = f2.floatValue();
            hc4 hc4Var = qc4Var.K;
            if (qc4Var.d0 >= 1.0f && hc4Var.getVisibility() == 0 && floatValue4 >= hc4Var.getTop() && floatValue4 <= hc4Var.getBottom()) {
                float scrollX = (floatValue3 + hc4Var.getScrollX()) - qc4.n();
                int i6 = 0;
                while (true) {
                    int[] iArr = qc4Var.G0;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i6] && scrollX <= r11 + qc4Var.H0[i6]) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList(qc4Var.getMedia());
            if (i4 >= arrayList.size() || getParentActivity() == null) {
                return;
            }
            String f5 = od4.f((pa7) arrayList.get(i4));
            pa7 message = qc4Var.getMessage();
            rd4 F02 = f5 != null ? F0(i, message, "open_media", f5) : null;
            pa7 pa7Var2 = (pa7) arrayList.get(0);
            PhotoViewer.r0().T1(null, this, null);
            if (!PhotoViewer.r0().n1(arrayList, i4, pa7.B0(pa7Var2.k), 0L, 0L, new ms7(this, i, message)) || F02 == null) {
                return;
            }
            r0(F02, true, null);
            return;
        }
        if (qc4Var != null && qc4Var.d0 > 0.5f && qc4Var.U && qc4Var.C0 > qc4Var.D0 && qc4Var.e0 < 1.0f) {
            if (qc4Var.getParent() instanceof View) {
                View view2 = (View) qc4Var.getParent();
                float showMoreBottom = qc4Var.getShowMoreBottom() + qc4Var.getY();
                if (showMoreBottom <= view2.getHeight() - view2.getPaddingBottom()) {
                }
            }
            String C1 = C1(i, pa7Var);
            HashMap hashMap = this.X;
            ws7 ws7Var = (ws7) hashMap.get(C1);
            if (ws7Var == null || ws7Var.b < 1.0f) {
                H1(F0(i, pa7Var, "expand", null));
            }
            if (ws7Var == null) {
                ws7Var = new ws7(this, 0.0f, 0.0f);
                hashMap.put(C1, ws7Var);
            }
            ws7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = pa7.B0(pa7Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", pa7Var.f1());
        bundle.putBoolean("from_news", true);
        if (getMessagesController().C(bundle, this, null, null)) {
            v0(i, pa7Var);
            kw1 kw1Var = new kw1(bundle);
            kw1Var.Ab = pa7Var;
            this.b0.b();
            E1(kw1Var, i, pa7Var);
            presentFragment(kw1Var);
        }
    }

    public final void d2(int i) {
        vs7 vs7Var;
        String str;
        vs7 vs7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        us7 us7Var = vs7Var2.g;
        int i2 = 0;
        while (us7Var != null && i2 < us7Var.getChildCount()) {
            View childAt = us7Var.getChildAt(i2);
            if (childAt instanceof qc4) {
                qc4 qc4Var = (qc4) childAt;
                if (qc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    pa7 message = qc4Var.getMessage();
                    float y = childAt.getY() + us7Var.getTranslationY();
                    pd4 pd4Var = (pd4) vs7Var2.d.get(G1(message.k));
                    long B0 = pa7.B0(message.k);
                    Integer num = (Integer) vs7Var2.e.get(G1(message.k));
                    int intValue = num != null ? num.intValue() : message.f1();
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = us7Var.getPaddingTop();
                    vs7Var = vs7Var2;
                    float height2 = us7Var.getHeight() - Math.max(us7Var.getPaddingBottom(), this.P);
                    if (pd4Var == null) {
                        pd4Var = F0;
                    }
                    pa7 message2 = qc4Var.getMessage();
                    if (Z0(i, message2)) {
                        ws7 ws7Var = (ws7) this.X.get(C1(i, message2));
                        str = (!qc4Var.U || qc4Var.C0 <= qc4Var.D0 || (ws7Var != null && ws7Var.b >= 1.0f)) ? "whole" : "cut";
                    } else {
                        str = "card";
                    }
                    qd4 a = lue.a(B0, intValue, j, y, height, paddingTop, height2, new pd4(pd4Var.a, pd4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    vs7Var2 = vs7Var;
                }
            }
            vs7Var = vs7Var2;
            i2++;
            vs7Var2 = vs7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0137  */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int size;
        int i5;
        int i6;
        us7 us7Var;
        us7 us7Var2;
        TL_feed.FeedPosition feedPosition;
        if (i == dv7.Q) {
            s1(1, true);
            return;
        }
        int i7 = dv7.R;
        vs7[] vs7VarArr = this.b;
        if (i == i7) {
            Y1(vs7VarArr[0]);
            Y1(vs7VarArr[1]);
            p0();
            boolean z = qt7.e(this.currentAccount).c;
            if (this.h0 || this.d0 || z == this.f0) {
                return;
            }
            this.f0 = z ? 1 : 0;
            ts1 ts1Var = this.x;
            if (ts1Var == null || ts1Var.getCurrentPosition() == z) {
                return;
            }
            this.g0 = true;
            this.x.setPosition(z ? 1 : 0);
            this.g0 = false;
            return;
        }
        byte b = 3;
        if (i == dv7.S) {
            TL_update.TL_updateReadFeed tL_updateReadFeed = (TL_update.TL_updateReadFeed) objArr[0];
            if (tL_updateReadFeed.filter_id != 0 || (feedPosition = tL_updateReadFeed.max_position) == null) {
                return;
            }
            vs7 vs7Var = vs7VarArr[1];
            if (Y0(feedPosition, vs7Var.H)) {
                vs7Var.H = tL_updateReadFeed.max_position;
                ml7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new sj7(messagesStorage, vs7Var.G, vs7Var.H, b));
                b2(1, true);
                return;
            }
            return;
        }
        if (i == dv7.r) {
            if (xi7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
                return;
            }
            int b2 = qt7.b(this.currentAccount);
            if (b2 != this.v0) {
                this.v0 = b2;
                Y1(vs7VarArr[1]);
            }
            q1();
            return;
        }
        if (i != 1) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (((Boolean) objArr[2]).booleanValue() || ((Integer) objArr[3]).intValue() != 0 || longValue >= 0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
        if (!we2.V(M0) || we2.r0(M0)) {
            return;
        }
        vs7 vs7Var2 = vs7VarArr[1];
        boolean z2 = vs7Var2.t;
        ArrayList arrayList = vs7Var2.a;
        if (!z2) {
            return;
        }
        if (vs7Var2.s && vs7Var2.x) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[1];
        boolean isEmpty = arrayList.isEmpty();
        if (isEmpty || (us7Var2 = vs7Var2.g) == null || us7Var2.getChildCount() <= 0) {
            i3 = -1;
        } else {
            i3 = vs7Var2.g.g3.K0();
            View m = i3 >= 0 ? vs7Var2.g.g3.m(i3) : null;
            if (m != null) {
                i4 = m.getTop() - vs7Var2.g.getPaddingTop();
                int size2 = arrayList.size();
                size = arrayList2.size();
                i5 = 0;
                i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TLRPC.Message message = ((pa7) obj).k;
                    if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && j0(vs7Var2, message, 0)) {
                        i5++;
                        if (!isEmpty && vs7Var2.H == null) {
                            vs7Var2.f.add(G1(message));
                        }
                    }
                }
                if (i5 <= 0) {
                    int size3 = arrayList.size() - size2;
                    if (isEmpty || size3 <= 0 || (us7Var = vs7Var2.g) == null) {
                        Y1(vs7Var2);
                    } else {
                        us7Var.h3.O(false);
                        if (i3 >= 0) {
                            vs7Var2.g.g3.g1(i3 + size3, i4);
                        }
                        e2();
                        b2(1, true);
                    }
                    X1(vs7Var2);
                    J1(1);
                    return;
                }
                return;
            }
        }
        i4 = 0;
        int size22 = arrayList.size();
        size = arrayList2.size();
        i5 = 0;
        i6 = 0;
        while (i6 < size) {
        }
        if (i5 <= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean e1(final int i, sgc sgcVar, View view) {
        final pa7 pa7Var;
        wz5 wz5Var;
        final int i2;
        boolean z;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        final zs7 zs7Var = this;
        final byte b = 1;
        final byte b2 = 0;
        if (view instanceof zb4) {
            zs7Var.R1((zb4) view);
        } else {
            Object obj = sgcVar.H;
            if (!(obj instanceof pa7) || !(view instanceof qc4)) {
                return Boolean.FALSE;
            }
            qc4 qc4Var = (qc4) view;
            final pa7 pa7Var2 = (pa7) obj;
            ArrayList arrayList = (ArrayList) sgcVar.I;
            ws7 ws7Var = (ws7) zs7Var.W.get(C1(i, pa7Var2));
            if (ws7Var == null) {
                ws7Var = zs7Var.V;
            }
            if (!ws7Var.b() && zs7Var.fragmentView != null) {
                boolean z2 = i != 1;
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(pa7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (zs7Var.Z0(i, pa7Var2)) {
                    final wz5 K = wz5.K(zs7Var, qc4Var);
                    if (z2) {
                        final byte b3 = 0;
                        Runnable runnable = new Runnable(zs7Var) { // from class: es7
                            public final /* synthetic */ zs7 b;

                            {
                                this.b = zs7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                pa7 pa7Var3 = pa7Var2;
                                int i4 = i;
                                wz5 wz5Var2 = K;
                                zs7 zs7Var2 = this.b;
                                zs7Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        wz5Var2.v();
                                        zs7Var2.N1(i4, pa7Var3, true);
                                        break;
                                    default:
                                        wz5Var2.B = true;
                                        wz5Var2.v();
                                        zs7Var2.N1(i4, pa7Var3, false);
                                        break;
                                }
                            }
                        };
                        final byte b4 = 1;
                        zs7Var = this;
                        Runnable runnable2 = new Runnable(zs7Var) { // from class: es7
                            public final /* synthetic */ zs7 b;

                            {
                                this.b = zs7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                pa7 pa7Var3 = pa7Var2;
                                int i4 = i;
                                wz5 wz5Var2 = K;
                                zs7 zs7Var2 = this.b;
                                zs7Var2.getClass();
                                switch (b42) {
                                    case 0:
                                        wz5Var2.v();
                                        zs7Var2.N1(i4, pa7Var3, true);
                                        break;
                                    default:
                                        wz5Var2.B = true;
                                        wz5Var2.v();
                                        zs7Var2.N1(i4, pa7Var3, false);
                                        break;
                                }
                            }
                        };
                        wz5Var = K;
                        i2 = i;
                        pa7Var = pa7Var2;
                        wz5Var.q(zs7Var.G0(22, runnable, runnable2));
                        wz5Var.k();
                    } else {
                        pa7Var = pa7Var2;
                        wz5Var = K;
                        i2 = i;
                    }
                    final String E0 = zs7Var.E0(i2, pa7Var);
                    if (E0 != null) {
                        boolean[] zArr = new boolean[1];
                        wz5Var.b(R.drawable.msg_block2, kh6.a0(null, null, zArr[0] ? 2131751315 : 2131751314, dcc.F0(E0, zArr, null, true)), new Runnable(zs7Var) { // from class: fs7
                            public final /* synthetic */ zs7 b;

                            {
                                this.b = zs7Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b2;
                                String str2 = E0;
                                zs7 zs7Var2 = this.b;
                                switch (b5) {
                                    case 0:
                                        zs7Var2.D0(str2);
                                        break;
                                    default:
                                        zs7Var2.D0(str2);
                                        break;
                                }
                            }
                        }, false);
                        wz5Var.H();
                    }
                    final byte b5 = 0;
                    wz5Var.b(R.drawable.msg_share, kh6.M0(2131745123, null), new Runnable(zs7Var) { // from class: gs7
                        public final /* synthetic */ zs7 b;

                        {
                            this.b = zs7Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    this.b.L0(i2, pa7Var, arrayList2);
                                    break;
                                default:
                                    this.b.L0(i2, pa7Var, arrayList2);
                                    break;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    zs7Var.fragmentView.getLocationInWindow(iArr);
                    int M0 = zs7Var.M0() + iArr[1];
                    int M = bm.M(72.0f) + ((zs7Var.fragmentView.getRootView().getHeight() - iArr[1]) - zs7Var.fragmentView.getHeight()) + zs7Var.H;
                    float M2 = (r2 - bm.M(16.0f)) / qc4Var.getWidth();
                    float M3 = bm.M(22.0f) / M2;
                    wz5Var.Z(new ss7(M3, M2, zs7Var.getThemedColor(nwb.d6)));
                    wz5Var.C = bm.M(22.0f);
                    z = true;
                    wz5Var.y = true;
                    wz5Var.z = true;
                    wz5Var.D = 0.5f;
                    wz5Var.l = (int) M3;
                    wz5Var.k = 0;
                    wz5Var.u = true;
                    wz5Var.v = true;
                    wz5Var.S = true;
                    wz5Var.b0 = M2;
                    wz5Var.c0 = true;
                    wz5Var.a0 = true;
                    wz5Var.W = M0;
                    wz5Var.X = M;
                    wz5Var.o0 = true;
                    wz5Var.g0 = true;
                    wz5Var.c0();
                } else if (zs7Var.getParentActivity() != null) {
                    Point point = bm.q;
                    if (point.x <= point.y) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", -pa7.B0(pa7Var2.k));
                        bundle2.putInt("message_id", pa7Var2.f1());
                        if (zs7Var.getMessagesController().C(bundle2, zs7Var, null, null)) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, zs7Var.resourceProvider, zs7Var.getParentActivity());
                            if (z2) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(zs7Var.G0(12, new Runnable(zs7Var) { // from class: ks7
                                    public final /* synthetic */ zs7 b;

                                    {
                                        this.b = zs7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b2;
                                        pa7 pa7Var3 = pa7Var2;
                                        int i4 = i;
                                        zs7 zs7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                zs7Var2.finishPreviewFragment();
                                                zs7Var2.N1(i4, pa7Var3, true);
                                                break;
                                            default:
                                                zs7Var2.finishPreviewFragment();
                                                zs7Var2.N1(i4, pa7Var3, false);
                                                break;
                                        }
                                    }
                                }, new Runnable(zs7Var) { // from class: ks7
                                    public final /* synthetic */ zs7 b;

                                    {
                                        this.b = zs7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b;
                                        pa7 pa7Var3 = pa7Var2;
                                        int i4 = i;
                                        zs7 zs7Var2 = this.b;
                                        switch (b6) {
                                            case 0:
                                                zs7Var2.finishPreviewFragment();
                                                zs7Var2.N1(i4, pa7Var3, true);
                                                break;
                                            default:
                                                zs7Var2.finishPreviewFragment();
                                                zs7Var2.N1(i4, pa7Var3, false);
                                                break;
                                        }
                                    }
                                }), k1f.o(-1, 64));
                                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(zs7Var.getParentActivity(), zs7Var.resourceProvider), k1f.o(-1, 8));
                            }
                            final String E02 = zs7Var.E0(i, pa7Var2);
                            if (E02 != null) {
                                boolean z3 = !z2;
                                boolean[] zArr2 = new boolean[1];
                                String a0 = kh6.a0(null, null, zArr2[0] ? 2131751315 : 2131751314, dcc.F0(E02, zArr2, null, true));
                                Runnable runnable3 = new Runnable(zs7Var) { // from class: fs7
                                    public final /* synthetic */ zs7 b;

                                    {
                                        this.b = zs7Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b;
                                        String str2 = E02;
                                        zs7 zs7Var2 = this.b;
                                        switch (b52) {
                                            case 0:
                                                zs7Var2.D0(str2);
                                                break;
                                            default:
                                                zs7Var2.D0(str2);
                                                break;
                                        }
                                    }
                                };
                                i3 = 2131745123;
                                bundle = bundle2;
                                str = null;
                                c8 F1 = F1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, R.drawable.msg_block2, a0, runnable3);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                F1.setMultiline(false);
                            } else {
                                bundle = bundle2;
                                str = null;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                i3 = 2131745123;
                            }
                            final byte b6 = 1;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            F1(actionBarPopupWindow$ActionBarPopupWindowLayout3, !z2 && E02 == null, true, R.drawable.msg_share, kh6.M0(i3, str), new Runnable(this) { // from class: gs7
                                public final /* synthetic */ zs7 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (b6) {
                                        case 0:
                                            this.b.L0(i, pa7Var2, arrayList2);
                                            break;
                                        default:
                                            this.b.L0(i, pa7Var2, arrayList2);
                                            break;
                                    }
                                }
                            });
                            Q0();
                            View view2 = this.fragmentView;
                            if (view2 != null && view2.getWidth() != 0) {
                                if (this.C0 == null) {
                                    wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                    this.C0 = wbVar;
                                    wbVar.setForeground(new ColorDrawable(vo2.o(getThemedColor(nwb.d6), 100)));
                                    this.C0.setImportantForAccessibility(2);
                                    this.C0.setOnClickListener(new xr7(this, (byte) 1));
                                    ((FrameLayout) this.fragmentView).addView(this.C0, k1f.c(-1.0f, -1));
                                }
                                int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(getThemedColor(nwb.d6));
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.11111111f, 0.11111111f);
                                this.C0.setVisibility(8);
                                this.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / dv7.J2));
                                this.C0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                this.C0.setAlpha(0.0f);
                                this.C0.setVisibility(0);
                                this.C0.bringToFront();
                                P1(false);
                            }
                            v0(i, pa7Var2);
                            kw1 kw1Var = new kw1(bundle);
                            if (presentFragmentAsPreviewWithMenu(kw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                kw1Var.ia = true;
                                z = true;
                            } else {
                                V0();
                                z = true;
                            }
                        }
                    }
                }
                if (view.getParent() instanceof us7) {
                    us7 us7Var = (us7) view.getParent();
                    us7Var.D3 = z;
                    us7Var.E3 = false;
                    us7Var.G0();
                    if (us7Var.getParent() != null) {
                        us7Var.getParent().requestDisallowInterceptTouchEvent(z);
                    }
                }
                return Boolean.TRUE;
            }
        }
        z = true;
        if (view.getParent() instanceof us7) {
        }
        return Boolean.TRUE;
    }

    public final void e2() {
        ts1 ts1Var;
        if (this.E == null || (ts1Var = this.x) == null) {
            return;
        }
        int currentPosition = ts1Var.getCurrentPosition();
        float positionAnimated = this.x.getPositionAnimated();
        float f = currentPosition;
        float U1 = bm.U1(M1(currentPosition), M1(positionAnimated > f ? currentPosition + 1 : currentPosition - 1), Math.abs(positionAnimated - f));
        float M = bm.M(48.0f);
        float M0 = (M0() - bm.M(9.0f)) - U1;
        float P0 = P0();
        this.E.setTranslationY(bm.U1(M0, P0, this.F));
        this.x.setTranslationY((P0 - M0) * this.F);
        float U12 = bm.U1(1.0f - (U1 / M), 1.0f, this.F);
        this.E.setAlpha(U12);
        this.E.setVisibility(U12 > 0.0f ? 0 : 4);
        this.E.setBlurredBackgroundVisibility(this.F);
        this.E.setTranslationZ(this.F > 0.0f ? bm.M(1.0f) : 0.0f);
        float f2 = 1.0f - this.F;
        ns7 ns7Var = this.y;
        if (ns7Var != null) {
            ns7Var.setAlpha(f2);
        }
        dua duaVar = this.T;
        if (duaVar != null) {
            duaVar.setAlpha(f2);
            this.T.setVisibility(f2 > 0.0f ? 0 : 4);
            xta xtaVar = this.simpleActionBar;
            if (xtaVar != null) {
                xtaVar.setMenuPillAlpha(f2);
            }
        }
        xta xtaVar2 = this.simpleActionBar;
        View backButton = xtaVar2 != null ? xtaVar2.getBackButton() : null;
        if (backButton != null) {
            backButton.setAlpha(f2);
            backButton.setVisibility(f2 > 0.0f ? 0 : 4);
            this.simpleActionBar.invalidate();
        }
        c2(0);
        c2(1);
    }

    public final void f1() {
        int K0 = K0();
        byte b = 1;
        if (K0 != 2) {
            if (K0 == 3) {
                m0(true);
                return;
            }
            if (this.f) {
                return;
            }
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return;
            }
            this.f = true;
            Z1(true);
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new qr7(this, tL_feed_setInterestCategories, b)), this.classGuid);
            return;
        }
        if (this.i0 == 0) {
            if (this.n0 == null) {
                this.n0 = U1();
            }
            HashSet hashSet2 = new HashSet();
            ArrayList d = qt7.d(this.currentAccount);
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                hashSet2.add(Integer.valueOf(((di7) obj).a));
            }
            HashSet hashSet3 = new HashSet(this.j0);
            hashSet3.retainAll(hashSet2);
            qt7.n(this.currentAccount, hashSet2, hashSet3);
            this.i0 = (byte) 2;
            Y1(this.b[1]);
            Z1(true);
            qt7.l(this.currentAccount, new as7(this, b));
        }
    }

    public final bt7 g0(int i) {
        if (i < 0) {
            return null;
        }
        bt7[] bt7VarArr = this.s0;
        if (i >= bt7VarArr.length) {
            return null;
        }
        if (bt7VarArr[i] == null) {
            bt7VarArr[i] = new bt7(this.currentAccount, i == 0);
        }
        return bt7VarArr[i];
    }

    public final void g1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        vs7[] vs7VarArr = this.b;
        if (!z) {
            this.r = true;
            Y1(vs7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        qt7 e = qt7.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        Z1(false);
        Y1(vs7VarArr[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h1(TLObject tLObject, vs7 vs7Var, int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        byte b;
        boolean z2;
        us7 us7Var;
        os7 os7Var;
        us7 us7Var2;
        us7 us7Var3;
        ArrayList<TL_feed.FeedItem> arrayList;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            qt7.a(this.currentAccount, qt7.p((TL_feed.FeedMessages) tLObject));
        }
        vs7Var.s = false;
        ArrayList arrayList2 = vs7Var.a;
        if (vs7Var.w) {
            vs7Var.w = false;
            s1(i, true);
            return;
        }
        if (i == 2 && !str.equals(this.R)) {
            if (TextUtils.isEmpty(this.R) || this.S != null) {
                Y1(vs7Var);
                return;
            } else {
                s1(i, true);
                return;
            }
        }
        boolean z3 = z || !vs7Var.t;
        vs7Var.t = true;
        vs7Var.x = false;
        if (z && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
            arrayList2.clear();
            vs7Var.b.clear();
            vs7Var.c.clear();
            vs7Var.d.clear();
            vs7Var.e.clear();
            vs7Var.p = null;
            vs7Var.r = Utilities.b.nextInt(3);
            vs7Var.G = null;
            vs7Var.u = false;
            vs7Var.J.clear();
            bt7 g0 = g0(i);
            if (g0 != null) {
                g0.d.clear();
            }
        }
        if (tLObject instanceof TL_feed.ForYouFeed) {
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            s0(forYouFeed.users, forYouFeed.chats);
            i2 = forYouFeed.items.size();
            ArrayList<TL_feed.FeedItem> arrayList3 = forYouFeed.items;
            int size = arrayList3.size();
            int i5 = 0;
            int i6 = 0;
            i3 = 0;
            while (i5 < size) {
                TL_feed.FeedItem feedItem = arrayList3.get(i5);
                i5++;
                TL_feed.FeedItem feedItem2 = feedItem;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                    i6++;
                    q0(vs7Var, Collections.singletonList(tL_feedItemMessage.message), new pd4(valueOf, i6, "preview"));
                    if (j0(vs7Var, tL_feedItemMessage.message, -1)) {
                        i3++;
                    }
                } else if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                    ArrayList<TLRPC.Message> arrayList4 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                    if (arrayList4 != null) {
                        i6++;
                        q0(vs7Var, arrayList4, new pd4(valueOf, i6, "preview"));
                    }
                    TLRPC.Message A1 = A1(arrayList4);
                    if (j0(vs7Var, A1, -1)) {
                        i3++;
                    }
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            TLRPC.Message message = arrayList4.get(i7);
                            i7++;
                            ArrayList<TL_feed.FeedItem> arrayList5 = arrayList3;
                            TLRPC.Message message2 = message;
                            ArrayList<TLRPC.Message> arrayList6 = arrayList4;
                            if (message2 != A1) {
                                j0(vs7Var, message2, -1);
                            }
                            arrayList3 = arrayList5;
                            arrayList4 = arrayList6;
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i == 0 && !this.s && !R0(vs7Var)) {
                        arrayList2.add(feedItem2);
                    }
                    arrayList3 = arrayList;
                }
                arrayList = arrayList3;
                arrayList3 = arrayList;
            }
        } else if (tLObject instanceof TL_feed.TL_feedMessages) {
            TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
            s0(tL_feedMessages.users, tL_feedMessages.chats);
            TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
            if (feedPosition != null && Y0(feedPosition, vs7Var.H)) {
                vs7Var.H = tL_feedMessages.read_max_position;
            }
            i2 = tL_feedMessages.messages.size();
            ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
            int size3 = arrayList7.size();
            int i8 = 0;
            i3 = 0;
            while (i8 < size3) {
                TLRPC.Message message3 = arrayList7.get(i8);
                i8++;
                if (j0(vs7Var, message3, -1)) {
                    i3++;
                }
            }
            TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
            if (feedPosition2 != null) {
                vs7Var.G = feedPosition2;
            } else if (!tL_feedMessages.messages.isEmpty()) {
                TLRPC.Message message4 = (TLRPC.Message) k10.g(1, tL_feedMessages.messages);
                TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                vs7Var.G = feedPosition3;
                feedPosition3.date = message4.date;
                feedPosition3.peer = message4.peer_id;
                feedPosition3.id = message4.id;
            }
        } else {
            if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                vs7Var.v = true;
            }
            i2 = 0;
            i3 = 0;
        }
        if (!vs7Var.v) {
            if (i != 2) {
                if (i == 0) {
                }
                vs7Var.u = r1;
                if (i != 0 || i == 1) {
                    J1(i);
                }
            }
            boolean z4 = true;
            vs7Var.u = z4;
            if (i != 0) {
            }
            J1(i);
        }
        boolean z5 = z3 & ((vs7Var.v || vs7Var.g == null) ? false : true);
        if (z5) {
            i4 = 0;
            vs7Var.g.h3.O(false);
        } else {
            i4 = 0;
            Y1(vs7Var);
        }
        if (z && !vs7Var.v && (us7Var3 = vs7Var.g) != null) {
            us7Var3.z0(i4);
        }
        if (z5 && (us7Var2 = vs7Var.g) != null) {
            us7Var2.getViewTreeObserver().addOnPreDrawListener(new jb(us7Var2, (byte) 7));
            us7Var2.invalidate();
        }
        if (!z || (os7Var = vs7Var.i) == null) {
            b = 0;
        } else {
            b = 0;
            os7Var.setRefreshing(false);
        }
        if (i == 1 && (us7Var = vs7Var.g) != null) {
            us7Var.post(new hs7(this, vs7Var, b));
        }
        if (i == 0) {
            if (z && !this.f && !R0(vs7Var)) {
                HashSet hashSet = this.d;
                hashSet.clear();
                hashSet.addAll(this.e);
            }
            z2 = true;
            Z1(true);
        } else {
            z2 = true;
        }
        if (i == 0 || i == z2) {
            b2(i, z2);
        }
        if (z) {
            t0(i);
        }
        us7 us7Var4 = vs7Var.g;
        if (us7Var4 != null) {
            us7Var4.post(new yr7(this, i, (byte) 3));
        }
    }

    public final boolean i0(vs7 vs7Var, pa7 pa7Var, int i) {
        TLRPC.Message message = pa7Var.k;
        byte b = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = pa7.B0(message) + ":" + message.id;
            HashSet hashSet = vs7Var.b;
            ArrayList arrayList = vs7Var.a;
            if (hashSet.add(str)) {
                if (vs7Var == this.b[2]) {
                    pa7Var.L5(this.R, true);
                }
                HashMap hashMap = vs7Var.e;
                String G1 = G1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(G1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(G1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = pa7.B0(pa7Var.k);
                    long j = pa7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = vs7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof pa7) {
                            pa7 pa7Var2 = (pa7) obj;
                            TLRPC.Message message2 = pa7Var2.k;
                            if (message2.grouped_id == j && pa7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(pa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = bh4.t(pa7Var2);
                                }
                                arrayList2.add(pa7Var);
                                Collections.sort(arrayList2, new bs7(b));
                                if (!TextUtils.isEmpty(pa7Var2.k.message) || TextUtils.isEmpty(pa7Var.k.message)) {
                                    pa7Var = pa7Var2;
                                } else {
                                    identityHashMap.remove(pa7Var2);
                                    arrayList.set(i3, pa7Var);
                                }
                                identityHashMap.put(pa7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(pa7Var);
                    return true;
                }
                arrayList.add(i, pa7Var);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void i1(TLObject tLObject, vs7 vs7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        us7 us7Var;
        if (this.h) {
            return;
        }
        if (tLObject instanceof TL_feed.FeedMessages) {
            qt7.a(this.currentAccount, qt7.p((TL_feed.FeedMessages) tLObject));
        }
        vs7Var.C = false;
        HashSet hashSet = vs7Var.f;
        ArrayList arrayList2 = vs7Var.a;
        if (vs7Var.s && vs7Var.x) {
            return;
        }
        boolean S0 = S0(vs7Var);
        if (S0 && (us7Var = vs7Var.g) != null) {
            if (us7Var.getChildCount() > 0) {
                i2 = vs7Var.g.g3.K0();
                View m = i2 >= 0 ? vs7Var.g.g3.m(i2) : null;
                if (m != null) {
                    i3 = m.getTop() - vs7Var.g.getPaddingTop();
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i == 0 || !(tLObject instanceof TL_feed.ForYouFeed)) {
                if (i == 1 || !(tLObject instanceof TL_feed.TL_feedMessages)) {
                }
                TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                s0(tL_feedMessages.users, tL_feedMessages.chats);
                TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                if (feedPosition != null && Y0(feedPosition, vs7Var.H)) {
                    vs7Var.H = tL_feedMessages.read_max_position;
                }
                ArrayList<TLRPC.Message> arrayList3 = tL_feedMessages.messages;
                int size = arrayList3.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        z = false;
                        break;
                    }
                    TLRPC.Message message = arrayList3.get(i4);
                    i4++;
                    TLRPC.Message message2 = message;
                    if (message2 != null && message2.peer_id != null) {
                        if (vs7Var.b.contains(pa7.B0(message2) + ":" + message2.id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (S0 && !z && tL_feedMessages.messages.size() >= 30) {
                    vs7Var.E = true;
                    b2(1, true);
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                int size2 = arrayList5.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size2) {
                    TLRPC.Message message3 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Message message4 = message3;
                    int size3 = arrayList2.size();
                    if (j0(vs7Var, message4, i5)) {
                        if (arrayList2.size() > size3) {
                            i5++;
                        }
                        arrayList4.add(G1(message4));
                    }
                }
                if (i5 <= 0) {
                    b2(1, true);
                    return;
                }
                if (S0 && vs7Var.H == null) {
                    hashSet.addAll(arrayList4);
                }
                X1(vs7Var);
                J1(1);
                us7 us7Var2 = vs7Var.g;
                if (us7Var2 != null) {
                    us7Var2.h3.O(false);
                    if (S0 && i2 >= 0) {
                        vs7Var.g.g3.g1(i2 + i5, i3);
                    }
                    vs7Var.g.post(new zr7(this, (byte) 6));
                    return;
                }
                return;
            }
            TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
            Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
            s0(forYouFeed.users, forYouFeed.chats);
            ArrayList arrayList6 = new ArrayList();
            ArrayList<TL_feed.FeedItem> arrayList7 = forYouFeed.items;
            int size4 = arrayList7.size();
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                TL_feed.FeedItem feedItem = arrayList7.get(i9);
                i9++;
                TL_feed.FeedItem feedItem2 = feedItem;
                ArrayList<TL_feed.FeedItem> arrayList8 = arrayList7;
                if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                    TLRPC.Message message5 = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                    arrayList = arrayList2;
                    i8++;
                    q0(vs7Var, Collections.singletonList(message5), new pd4(valueOf, i8, "preview"));
                    int size5 = arrayList.size();
                    if (j0(vs7Var, message5, i7)) {
                        if (arrayList.size() > size5) {
                            i7++;
                        }
                        arrayList6.add(G1(message5));
                    }
                } else {
                    arrayList = arrayList2;
                    if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                        ArrayList<TLRPC.Message> arrayList9 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                        if (arrayList9 != null) {
                            i8++;
                            q0(vs7Var, arrayList9, new pd4(valueOf, i8, "preview"));
                        }
                        TLRPC.Message A1 = A1(arrayList9);
                        int size6 = arrayList.size();
                        if (j0(vs7Var, A1, i7)) {
                            if (arrayList.size() > size6) {
                                i7++;
                            }
                            if (A1 != null) {
                                arrayList6.add(G1(A1));
                            }
                        }
                        if (arrayList9 != null) {
                            int size7 = arrayList9.size();
                            int i10 = 0;
                            while (i10 < size7) {
                                TLRPC.Message message6 = arrayList9.get(i10);
                                i10++;
                                ArrayList<TLRPC.Message> arrayList10 = arrayList9;
                                TLRPC.Message message7 = message6;
                                if (message7 != A1) {
                                    j0(vs7Var, message7, i7);
                                }
                                arrayList9 = arrayList10;
                            }
                        }
                    }
                }
                arrayList7 = arrayList8;
                arrayList2 = arrayList;
            }
            if (i7 > 0) {
                if (S0) {
                    hashSet.addAll(arrayList6);
                }
                X1(vs7Var);
                J1(0);
                us7 us7Var3 = vs7Var.g;
                if (us7Var3 != null) {
                    us7Var3.h3.O(false);
                    if (S0 && i2 >= 0) {
                        vs7Var.g.g3.g1(i2 + i7, i3);
                    }
                    vs7Var.g.post(new zr7(this, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        i2 = -1;
        i3 = 0;
        if (i == 0) {
        }
        if (i == 1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // bp6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(vs7 vs7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            if (!vs7Var.b.contains(pa7.B0(message) + ":" + message.id)) {
                return i0(vs7Var, new pa7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final /* synthetic */ rc4 j1(Context context, boolean z) {
        return new rc4(this.resourceProvider, context, !z);
    }

    public final void k1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tL_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tL_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = qt7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                qt7.e(i).r(i);
            }
            this.s = true;
            vs7[] vs7VarArr = this.b;
            for (int size = vs7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (vs7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    vs7VarArr[0].a.remove(size);
                }
            }
            Y1(vs7VarArr[0]);
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, kh6.M0(2131747967, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(nwb.wj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            kwb.x(null, 2131747968, m41.b0(this), null);
        }
        Z1(true);
    }

    public final void l0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = U1();
        }
        int i = this.currentAccount;
        byte b = 1;
        if (!xi7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            xi7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        qt7 e = qt7.e(i);
        e.a = z;
        e.q(i);
        if (T1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Y1(this.b[1]);
        qt7.l(this.currentAccount, new as7(this, b));
    }

    public final void l1() {
        kj5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void m0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            qt7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        byte b = 0;
        if (!xi7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            xi7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        qt7 e = qt7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Y1(this.b[0]);
        Z1(true);
        if (z) {
            qt7.k(this.currentAccount, new as7(this, b));
        } else {
            bm.g3(new zr7(this, (byte) 3), 420L);
        }
        p0();
    }

    public final void m1(wz5 wz5Var, at7 at7Var) {
        wz5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = at7Var.b;
            m41 b0 = m41.b0(this);
            iwb iwbVar = this.resourceProvider;
            zr7 zr7Var = new zr7(this, (byte) 7);
            js7 js7Var = new js7(this, at7Var, (byte) 3);
            int i2 = tj9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(parentActivity, iwbVar, 0L, bArr, js7Var, b0, zr7Var, i));
        }
    }

    public final void n0(int i) {
        View m;
        float U0;
        rs7 rs7Var = this.Y[i];
        us7 us7Var = this.b[i].g;
        if (rs7Var == null || us7Var == null || (m = us7Var.g3.m(rs7Var.e)) == null) {
            return;
        }
        boolean z = rs7Var.h;
        ws7 ws7Var = this.V;
        if (z) {
            float U02 = U0(m, -1.0f);
            float f = rs7Var.i - (rs7Var.j * U02);
            float f2 = rs7Var.k;
            float max = f2 >= 1.0f ? 0.0f : Math.max(0.0f, Math.min(1.0f, (ws7Var.a - f2) / (1.0f - f2)));
            float f3 = rs7Var.n;
            float f4 = 1.0f - max;
            U0 = f3 - (Math.max(0.0f, f3 - rs7Var.l) * f4);
            float f5 = rs7Var.o;
            float max2 = (Math.max(0.0f, rs7Var.m - f5) * f4) + f5;
            if (f + U02 > max2) {
                f = max2 - U02;
            }
            if (f >= U0) {
                U0 = f;
            }
        } else {
            if (!rs7Var.d) {
                rs7Var.b = Math.round(r2) - ((rs7Var.f + rs7Var.g) - (U0(m, ws7Var.b) / 2.0f));
                rs7Var.d = true;
            }
            U0 = ((rs7Var.f + rs7Var.g) - (U0(m, -1.0f) / 2.0f)) + rs7Var.b;
        }
        rs7Var.a = U0;
        rs7Var.c = true;
        us7Var.g3.g1(rs7Var.e, Math.round(U0) - us7Var.getPaddingTop());
    }

    public final /* synthetic */ void n1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = qt7.g(this.currentAccount);
        if (g == null) {
            g = qt7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(fu7.l(this.currentAccount));
        Y1(this.b[0]);
        Z1(true);
    }

    public final void o0(int i, hl4 hl4Var) {
        if (this.h) {
            return;
        }
        vs7 vs7Var = this.b[i];
        vs7Var.A = false;
        vs7Var.B = true;
        hl7 hl7Var = (hl7) hl4Var.b;
        if (hl7Var == null || ((ArrayList) hl4Var.c) == null || !vs7Var.a.isEmpty() || ((ArrayList) hl4Var.c).isEmpty()) {
            if (!vs7Var.t) {
                s1(i, false);
                return;
            } else {
                if (vs7Var.D) {
                    v1(i);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = (ArrayList) hl4Var.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i0(vs7Var, (pa7) obj, -1);
        }
        vs7Var.G = hl7Var.d;
        vs7Var.H = hl7Var.e;
        vs7Var.t = true;
        us7 us7Var = vs7Var.g;
        if (us7Var != null) {
            us7Var.h3.O(false);
            vs7Var.g.post(new yr7(this, i, (byte) 4));
        }
        v1(i);
    }

    public final void o1(String str) {
        if (str.equals(fu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            y3f.b(this, fd4.P, fu7.l(this.currentAccount), new HashSet(hashSet), null, new as7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Y1(this.b[0]);
        Z1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        x0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || !((ActionBarLayout) jq5Var).w()) {
            V0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, dv7.Q);
        byte b = 1;
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, dv7.R);
        getNotificationCenter().b(this, dv7.S);
        getNotificationCenter().b(this, dv7.r);
        boolean z = qt7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        byte b2 = 3;
        if (!z || z) {
            hl4[] hl4VarArr = this.D0;
            if (hl4VarArr[z ? 1 : 0] == null) {
                vs7 vs7Var = this.b[z ? 1 : 0];
                if (!vs7Var.A && !vs7Var.B) {
                    int i2 = this.currentAccount;
                    hl4 hl4Var = new hl4();
                    ml7 a0 = ml7.a0(i2);
                    a0.a.b(new yb5((Object) a0, z ? 1 : 0, (Object) new rr0(i2, hl4Var, b2), (byte) 15));
                    hl4VarArr[z ? 1 : 0] = hl4Var;
                }
            }
        }
        if (fu7.f(this.currentAccount)) {
            Utilities.e.b(new qo3((byte) 21));
        }
        q1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, b2));
        while (true) {
            nd4[] nd4VarArr = this.Z;
            if (i >= nd4VarArr.length) {
                break;
            }
            nd4VarArr[i] = new nd4(this.currentAccount, i == 2 ? "search" : i == 1 ? "added" : "feed");
            i++;
        }
        bm.g3(this.a0, 100L);
        String i4 = od4.i(this.currentAccount);
        if (i4 != null) {
            od4.e.postRunnable(new xw2(i4, b));
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        HashMap hashMap = this.A0;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            getFileLoader().f(((ys7) it.next()).b);
        }
        hashMap.clear();
        V0();
        this.h = true;
        bm.r(this.a0);
        xd4 xd4Var = this.b0;
        xd4Var.e &= xd4Var.d;
        xd4Var.b();
        for (nd4 nd4Var : this.Z) {
            nd4Var.a.b(false);
            nd4Var.a();
        }
        fya fyaVar = this.V.c;
        if (fyaVar != null) {
            fyaVar.d();
        }
        Iterator it2 = this.W.values().iterator();
        while (it2.hasNext()) {
            fya fyaVar2 = ((ws7) it2.next()).c;
            if (fyaVar2 != null) {
                fyaVar2.d();
            }
        }
        Iterator it3 = this.X.values().iterator();
        while (it3.hasNext()) {
            fya fyaVar3 = ((ws7) it3.next()).c;
            if (fyaVar3 != null) {
                fyaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        zr7 zr7Var = this.S;
        if (zr7Var != null) {
            bm.r(zr7Var);
        }
        getNotificationCenter().n(this, dv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.R);
        getNotificationCenter().n(this, dv7.S);
        getNotificationCenter().n(this, dv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (vs7 vs7Var : this.b) {
            hs7 hs7Var = vs7Var.I;
            if (hs7Var != null) {
                bm.r(hs7Var);
                vs7Var.I.run();
            }
            vs7Var.g = null;
            vs7Var.h = null;
            vs7Var.i = null;
            vs7Var.j = null;
            vs7Var.k = null;
            vs7Var.l = null;
            vs7Var.m = null;
            vs7Var.n = null;
            vs7Var.o = null;
            vs7Var.p = null;
            vs7Var.q = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ts1 ts1Var;
        super.onResume();
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || !((ActionBarLayout) jq5Var).w()) {
            V0();
        }
        w0();
        if (!this.d0 || (ts1Var = this.x) == null) {
            return;
        }
        v1(ts1Var.getCurrentPosition());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(nwb.d6));
            }
            ol3 ol3Var = this.E;
            if (ol3Var != null) {
                ol3Var.updateColors();
            }
            getThemedColor(nwb.n6);
            for (int i = 0; i < 2; i++) {
                vs7 vs7Var = this.b[i];
                int i2 = nwb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = vs7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = vs7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = vs7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(nwb.Di);
                    int r1 = nwb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(nwb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            V0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.C0;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.C0;
        if (z) {
            f = 1.0f - f;
        }
        wbVar2.setAlpha(f);
    }

    @Override // pad
    public final void p(sbd sbdVar) {
        int i = sbdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        Z1(false);
    }

    public final void p0() {
        for (vs7 vs7Var : this.b) {
            if (vs7Var.g != null) {
                for (int i = 0; i < vs7Var.g.getChildCount(); i++) {
                    View childAt = vs7Var.g.getChildAt(i);
                    if (childAt instanceof qc4) {
                        ((qc4) childAt).D(true);
                    }
                }
            }
        }
        W1(0);
    }

    public final /* synthetic */ void p1() {
        this.glassEngine.g();
    }

    public final void q1() {
        if (this.h || xi7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            return;
        }
        xi7 messagesController = getMessagesController();
        if (messagesController.V1.get(1) || messagesController.W0(1).size() >= 1000) {
            return;
        }
        boolean z = messagesController.W1.get(1);
        boolean z2 = !z;
        if (z && messagesController.X1.get(1)) {
            return;
        }
        messagesController.d3(1, -1, 100, z2, null);
    }

    public final void r0(rd4 rd4Var, boolean z, String str) {
        this.b0.a(rd4Var, z, PhotoViewer.C0() && PhotoViewer.r0().V0());
        od4.c(this.currentAccount, rd4Var, str);
    }

    public final void r1() {
        if (this.n || this.h) {
            return;
        }
        this.n = true;
        this.r = false;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ds7(this, (byte) 0)), this.classGuid);
    }

    public final void s0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        os7 os7Var;
        vs7 vs7Var = this.b[i];
        if (this.h) {
            return;
        }
        if (vs7Var.s) {
            vs7Var.w |= z;
            return;
        }
        if (z || !vs7Var.u) {
            if (i == 2) {
                if (TextUtils.isEmpty(this.R)) {
                    return;
                }
                if (!z && (this.S != null || !vs7Var.t)) {
                    return;
                }
            }
            String str = this.R;
            vs7Var.x = z;
            vs7Var.y = z;
            if (z) {
                vs7Var.f.clear();
                vs7Var.E = false;
                if (i == 0 || i == 1) {
                    vs7Var.F = System.currentTimeMillis();
                    b2(i, true);
                }
            } else if (!vs7Var.t && (i == 0 || i == 1)) {
                vs7Var.F = System.currentTimeMillis();
            }
            if (z && (os7Var = vs7Var.i) != null) {
                os7Var.setRefreshing(true);
            }
            vs7Var.s = true;
            vs7Var.v = false;
            Y1(vs7Var);
            if (z) {
                I1(i);
            }
            if (i == 0 || i == 2) {
                TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                tL_feed_getForYou2.limit = 30;
                if (i == 2) {
                    tL_feed_getForYou2.query = str;
                }
                tL_feed_getForYou2.refresh = i == 0 && z && vs7Var.z;
                vs7Var.z = false;
                tL_feed_getForYou = tL_feed_getForYou2;
            } else {
                TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                tL_feed_getFeed.limit = 30;
                tL_feed_getFeed.offset_position = z ? null : vs7Var.G;
                tL_feed_getForYou = tL_feed_getFeed;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new og7(this, vs7Var, i, str, z)), this.classGuid);
        }
    }

    public final void t0(int i) {
        this.B0[i] = -1;
        vs7 vs7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            ys7 ys7Var = (ys7) ((Map.Entry) it.next()).getValue();
            if (ys7Var.c == i) {
                ArrayList arrayList = vs7Var.a;
                pa7 pa7Var = ys7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    } else if (arrayList.get(i2) == pa7Var) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ys7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void t1(int i) {
        if (i == 0 || i == 1) {
            vs7 vs7Var = this.b[i];
            if (vs7Var.A || vs7Var.B || this.h) {
                return;
            }
            vs7Var.A = true;
            hl4[] hl4VarArr = this.D0;
            hl4 hl4Var = hl4VarArr[i];
            hl4VarArr[i] = null;
            if (hl4Var == null) {
                int i2 = this.currentAccount;
                hl4Var = new hl4();
                ml7 a0 = ml7.a0(i2);
                a0.a.b(new yb5((Object) a0, i, (Object) new rr0(i2, (Object) hl4Var, (byte) 3), (byte) 15));
            }
            if (hl4Var.a) {
                o0(i, hl4Var);
            } else {
                hl4Var.d = new yb5((Object) this, i, (Object) hl4Var, (byte) 18);
            }
        }
    }

    public final rs7 u0(int i) {
        int S;
        us7 us7Var = this.b[i].g;
        if (us7Var == null || us7Var.getChildCount() == 0 || !us7Var.canScrollVertically(-1)) {
            return null;
        }
        float height = (us7Var.getHeight() - us7Var.getPaddingBottom()) / 2.0f;
        for (int i2 = 0; i2 < us7Var.getChildCount(); i2++) {
            View childAt = us7Var.getChildAt(i2);
            if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                rs7 rs7Var = new rs7();
                rs7Var.e = S;
                rs7Var.f = height;
                rs7Var.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                return rs7Var;
            }
        }
        return null;
    }

    public final void u1(vs7 vs7Var) {
        us7 us7Var;
        int i;
        int i2;
        if (this.h || (us7Var = vs7Var.g) == null) {
            return;
        }
        int K0 = us7Var.g3.K0();
        int M0 = vs7Var.g.g3.M0();
        if (K0 >= 0) {
            TLRPC.Message message = null;
            while (K0 <= M0) {
                sgc G = vs7Var.g.h3.G(K0);
                if (G != null) {
                    Object obj = G.H;
                    if (obj instanceof pa7) {
                        TLRPC.Message message2 = ((pa7) obj).k;
                        if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                            message = message2;
                        }
                    }
                }
                K0++;
            }
            if (message != null) {
                TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                feedPosition.date = message.date;
                feedPosition.peer = message.peer_id;
                feedPosition.id = message.id;
                if (Y0(feedPosition, vs7Var.H)) {
                    vs7Var.H = feedPosition;
                    ml7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new sj7(messagesStorage, vs7Var.G, vs7Var.H, (byte) 3));
                    byte b = 1;
                    b2(1, true);
                    hs7 hs7Var = vs7Var.I;
                    if (hs7Var != null) {
                        bm.r(hs7Var);
                    }
                    hs7 hs7Var2 = new hs7(this, vs7Var, b);
                    vs7Var.I = hs7Var2;
                    bm.g3(hs7Var2, 500L);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, pa7 pa7Var) {
        String j;
        String str;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fu7 fu7Var = this.o0;
        if (i != 0 || pa7Var == null || fu7Var.k(pa7Var.k) != 2 || (j = fu7Var.j(pa7Var.k)) == null || "?".equals(j)) {
            return;
        }
        ndc ndcVar = getMessagesController().l4;
        String l = fu7.l(this.currentAccount);
        ndcVar.getClass();
        StringBuilder sb = new StringBuilder("opened ");
        if (pa7Var == null) {
            str = null;
        } else {
            str = pa7.B0(pa7Var.k) + "_" + pa7Var.f1();
        }
        j07.u(sb, str, " ", j, ">");
        sb.append(l);
        sb.append(" text=");
        sb.append((pa7Var == null || pa7Var.k.translatedText == null) ? false : true);
        sb.append(" tlang=");
        sb.append(pa7Var != null ? pa7Var.k.translatedToLanguage : null);
        sb.append(" edit=");
        sb.append(pa7Var == null ? 0 : pa7Var.k.edit_date);
        Log.d("NEWSTR", sb.toString());
        if (pa7Var == null || pa7Var.k == null || TextUtils.isEmpty(j) || TextUtils.isEmpty(l) || j.equals(l) || (tL_textWithEntities = (message = pa7Var.k).translatedText) == null || TextUtils.isEmpty(tL_textWithEntities.text) || !l.equals(message.translatedToLanguage)) {
            return;
        }
        long B0 = pa7.B0(pa7Var.k);
        gdc gdcVar = new gdc();
        gdcVar.a = message.edit_date;
        gdcVar.b = j;
        gdcVar.c = l;
        gdcVar.d = message.translatedText;
        synchronized (ndcVar.w) {
            ndcVar.w.put(B0 + "_" + message.id, gdcVar);
        }
        Log.d("NEWSTR", "premium=" + ndcVar.getUserConfig().p() + " chatTr=" + ndcVar.r() + " avail=" + ndcVar.v(B0) + " hasSetting=" + ndcVar.a.indexOfKey(B0) + " hidden=" + ndcVar.z(B0) + " restricted=" + ndcVar.w(j) + " chatTo=" + ndcVar.m(B0));
        if (!ndcVar.getUserConfig().p() || !ndcVar.r() || !ndcVar.v(B0) || ndcVar.a.indexOfKey(B0) >= 0 || ndcVar.z(B0) || ndcVar.w(j)) {
            return;
        }
        synchronized (ndcVar) {
            ndcVar.b.add(Long.valueOf(B0));
            ndcVar.e.put(Long.valueOf(B0), j);
            if (!l.equals(ndcVar.m(B0))) {
                ndcVar.d.put(Long.valueOf(B0), l);
            }
            ndcVar.a.put(B0, Boolean.TRUE);
        }
        ndcVar.I();
        ArrayList arrayList = (ArrayList) ndcVar.n.U.f(B0);
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                pa7 pa7Var2 = (pa7) obj;
                if (pa7Var2 != null && ndcVar.a(pa7Var2.k) && pa7Var2.h6(false)) {
                    dv7.f(ndcVar.currentAccount).k(2, 0);
                }
            }
        }
        dv7.f(ndcVar.currentAccount).k(dv7.R1, Long.valueOf(B0), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (this.h) {
            return;
        }
        if (i == 0 || i == 1) {
            vs7[] vs7VarArr = this.b;
            vs7 vs7Var = vs7VarArr[i];
            if (!vs7Var.B) {
                vs7Var.D = true;
                return;
            }
            if (!S0(vs7Var)) {
                vs7Var.D = false;
                vs7Var.F = System.currentTimeMillis();
                return;
            }
            if (vs7Var.s || vs7Var.C) {
                vs7Var.D = false;
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                long j = vs7Var.F;
                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                    vs7Var.D = false;
                    return;
                }
            }
            vs7Var.D = false;
            vs7Var.F = currentTimeMillis;
            if (this.h) {
                return;
            }
            if (i == 0 || i == 1) {
                vs7 vs7Var2 = vs7VarArr[i];
                if (vs7Var2.C || vs7Var2.s) {
                    return;
                }
                vs7Var2.C = true;
                if (i == 0) {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou.limit = 30;
                    tL_feed_getFeed = tL_feed_getForYou;
                } else {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed2.limit = 30;
                    tL_feed_getFeed2.offset_position = null;
                    tL_feed_getFeed = tL_feed_getFeed2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new jh7(this, vs7Var2, i)), this.classGuid);
            }
        }
    }

    @Override // bp6
    public final void w() {
        int currentPosition;
        if (this.O) {
            currentPosition = 2;
        } else {
            ts1 ts1Var = this.x;
            currentPosition = ts1Var != null ? ts1Var.getCurrentPosition() : -1;
        }
        if (currentPosition >= 0) {
            vs7[] vs7VarArr = this.b;
            if (vs7VarArr[currentPosition].g != null) {
                if (currentPosition == 1 && vs7VarArr[1].E) {
                    y1(1);
                } else {
                    K1(currentPosition);
                }
            }
        }
    }

    public final void w0() {
        int i = this.w;
        int i2 = bna.R0;
        if (i != i2) {
            this.w = i2;
            for (vs7 vs7Var : this.b) {
                us7 us7Var = vs7Var.g;
                if (us7Var != null) {
                    us7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < vs7Var.g.getChildCount(); i3++) {
                        View childAt = vs7Var.g.getChildAt(i3);
                        if (childAt instanceof qc4) {
                            qc4 qc4Var = (qc4) childAt;
                            if (qc4Var.F0 != bna.R0) {
                                pa7 pa7Var = qc4Var.Q;
                                if (pa7Var != null) {
                                    qc4Var.x(pa7Var, qc4Var.R);
                                } else {
                                    qc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void w1() {
        if (this.h) {
            return;
        }
        x1();
        ws7 ws7Var = this.V;
        if (ws7Var.b()) {
            return;
        }
        Iterator it = this.W.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            ws7 ws7Var2 = (ws7) it.next();
            if (ws7Var2.b()) {
                z = true;
            } else if (ws7Var2.b == ws7Var.b) {
                it.remove();
            }
        }
        Iterator it2 = this.X.values().iterator();
        while (it2.hasNext()) {
            z |= ((ws7) it2.next()).b();
        }
        if (z) {
            return;
        }
        Arrays.fill(this.Y, (Object) null);
        vs7[] vs7VarArr = this.b;
        for (vs7 vs7Var : vs7VarArr) {
            us7 us7Var = vs7Var.g;
            if (js8.A(us7Var)) {
                int i = us7.G3;
                us7Var.S1();
            }
        }
        for (int i2 = 0; i2 < vs7VarArr.length; i2++) {
            D1(i2);
            B1(i2);
        }
    }

    public final void x0() {
        ol3 ol3Var = this.E;
        if (ol3Var == null || !this.N) {
            return;
        }
        ol3Var.post(new o97(ol3Var, (byte) 17));
        this.E.r.getText().clear();
        bm.w1(this.E.r);
        this.E.r.clearFocus();
        this.E.setCloseButtonVisible(false);
        Q1(false);
    }

    public final void x1() {
        int i = 0;
        while (true) {
            vs7[] vs7VarArr = this.b;
            if (i >= vs7VarArr.length) {
                return;
            }
            us7 us7Var = vs7VarArr[i].g;
            if (us7Var != null) {
                for (int i2 = 0; i2 < us7Var.getChildCount(); i2++) {
                    View childAt = us7Var.getChildAt(i2);
                    if (childAt instanceof qc4) {
                        ((qc4) childAt).B();
                    } else if (childAt instanceof zb4) {
                        ((zb4) childAt).p();
                    }
                }
                n0(i);
            }
            i++;
        }
    }

    public final void y0(String str) {
        if (bm.g(str)) {
            m41.b0(this).i(kh6.M0(2131743780, null)).j();
        }
    }

    public final void y1(int i) {
        if (i == 0 || i == 1) {
            vs7 vs7Var = this.b[i];
            if (i == 1 && vs7Var.E) {
                vs7Var.E = false;
                b2(1, true);
                s1(1, true);
            } else {
                vs7Var.f.clear();
                b2(i, true);
                K1(i);
            }
        }
    }

    public final FrameLayout z0(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, k1f.e(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        linearLayout.addView(lf0Var, k1f.r(dv7.N1, dv7.N1, 1));
        dy6.d0(this.currentAccount).f2(lf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(i == 1 ? 2131747979 : i == 2 ? 2131747980 : 2131747981, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = js8.m(linearLayout, textView, k1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        m.setText(kh6.M0(i == 1 ? 2131747982 : i == 2 ? 2131747983 : 2131747984, null));
        m.setTextSize(14.0f);
        lxb.X(m, nwb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void z1(at7 at7Var) {
        bt7 bt7Var;
        if (TextUtils.isEmpty(at7Var.f) || getParentActivity() == null) {
            return;
        }
        bt7[] bt7VarArr = this.s0;
        int length = bt7VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                bt7Var = null;
                break;
            }
            bt7Var = bt7VarArr[i];
            if (bt7Var != null && (bt7Var.d.contains(at7Var) || bt7Var.c.contains(at7Var))) {
                break;
            } else {
                i++;
            }
        }
        if (bt7Var != null) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = at7Var.b.random_id;
            tL_messages_clickSponsoredMessage.media = false;
            ConnectionsManager.getInstance(bt7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
        }
        v11.t(getParentActivity(), Uri.parse(at7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
    }

    @Override // pad
    public final void x() {
    }
}
