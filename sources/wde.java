// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class wde extends oa {
    public fi0 I;
    public tde M;
    public tde N;
    public int O;
    public boolean P;
    public jhe Q;
    public boolean R;
    public final oo9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jhe w;
    public final krd x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ze S = new ze(this, 5);

    public wde(oo9 oo9Var, Context context, int i, int i2, boolean z, jhe jheVar, krd krdVar) {
        this.d = oo9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jheVar;
        this.x = krdVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        kce I = lce.I(i);
        return I != null && I.g();
    }

    @Override // no9
    public boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        lce G = G(pp9Var.b());
        if (i >= 10000) {
            kce I = lce.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 25 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        return G == null || G.g;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                tde tdeVar = (tde) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(tdeVar.a, tdeVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final lce G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (lce) arrayList.get(i);
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            tde tdeVar = (tde) arrayList.get(i2);
            if (i >= tdeVar.a && i <= tdeVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return ord.u0(i, this.x);
    }

    public final boolean J(int i) {
        lce G = G(i);
        lce G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        tde tdeVar = this.N;
        if (tdeVar != null) {
            tdeVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        tde tdeVar = new tde();
        this.N = tdeVar;
        tdeVar.a = this.H.size();
        tde tdeVar2 = this.N;
        tdeVar2.b = -1;
        this.L.add(tdeVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        oo9 oo9Var = this.d;
        if (oo9Var != null && oo9Var.h1() && oo9Var.getSectionsDrawBackground()) {
            return false;
        }
        if (i >= 10000) {
            return true;
        }
        switch (i) {
            case -5:
            case -3:
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 27:
            case 28:
            case 29:
            case e38.S /* 30 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
                return true;
            case -4:
            case -2:
            case -1:
            case 2:
            case 7:
            case 8:
            case 26:
            case 31:
            case 38:
            default:
                return false;
        }
    }

    public void O(boolean z) {
        oo9 oo9Var = this.d;
        if (oo9Var == null || !oo9Var.g0()) {
            Q(z);
        } else {
            oo9Var.post(new vc8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof hrd) {
            ((hrd) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = qsd.b;
            if (N(pp9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? ord.b5 : ord.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        oo9 oo9Var = this.d;
        if (oo9Var == null || !oo9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            jhe jheVar = this.w;
            if (jheVar != null) {
                jheVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(pp9 pp9Var, boolean z) {
        if (pp9Var != null) {
            View view = pp9Var.a;
            int i = pp9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((ki9) view).setReorder(z);
            } else {
                kce I = lce.I(i);
                if (I != null) {
                    I.a(this.d, view, G(pp9Var.b()));
                }
            }
        }
    }

    public final void S() {
        oo9 oo9Var = this.d;
        if (oo9Var != null) {
            ArrayList arrayList = oo9Var.O2;
            if (arrayList == null) {
                oo9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tde tdeVar = (tde) obj;
                oo9Var.O2.add(Long.valueOf(an.y2(tdeVar.a, tdeVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.H;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.K.clear();
        this.L.clear();
        jhe jheVar = this.w;
        if (jheVar != null) {
            jheVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        tde tdeVar = this.M;
        if (tdeVar != null) {
            tdeVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            tde tdeVar2 = this.M;
            if (tdeVar2.a == tdeVar2.b) {
                this.K.remove(tdeVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        tde tdeVar = new tde();
        this.M = tdeVar;
        tdeVar.a = this.H.size() + (this.J ? 1 : 0);
        tde tdeVar2 = this.M;
        tdeVar2.b = -1;
        this.K.add(tdeVar2);
    }

    @Override // to9
    public final int b() {
        return this.H.size();
    }

    @Override // to9
    public final int d(int i) {
        lce G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(pp9 pp9Var, int i) {
        String str;
        xod xodVar;
        ImageReceiver imageReceiver;
        long j;
        oz5 oz5Var;
        String str2;
        lce lceVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        oo9 oo9Var = this.d;
        krd krdVar = this.x;
        lce G = G(i);
        lce G2 = G(i + 1);
        lce G3 = G(i - 1);
        if (G != null) {
            int i4 = pp9Var.f;
            View view = pp9Var.a;
            boolean J = J(i);
            P(pp9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        up9 up9Var = (up9) view;
                        if (up9Var.getChildCount() != (G.c == null ? 0 : 1) || up9Var.getChildAt(0) != G.c) {
                            up9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                an.F2(view2);
                                up9Var.addView(G.c, tzg.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case -4:
                    case -2:
                    case -1:
                        FrameLayout frameLayout = (FrameLayout) view;
                        frameLayout.setClipChildren(!G.e);
                        frameLayout.setClipToPadding(!G.e);
                        if (frameLayout.getChildCount() != (G.c == null ? 0 : 1) || frameLayout.getChildAt(0) != G.c) {
                            frameLayout.removeAllViews();
                            View view3 = G.c;
                            if (view3 != null) {
                                an.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? tzg.c(G.A, -1) : tzg.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        sde sdeVar = (sde) view;
                        sdeVar.setMinusHeight(G.A);
                        sdeVar.setMinusPadding(e1g.a(G.z, 1));
                        if (sdeVar.getChildCount() != (G.c == null ? 0 : 1) || sdeVar.getChildAt(0) != G.c) {
                            sdeVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                an.F2(view4);
                                sdeVar.addView(G.c, tzg.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        or5 or5Var = (or5) view;
                        or5Var.setText(G.m);
                        or5Var.b(G.g);
                        break;
                    case 2:
                        s1e s1eVar = (s1e) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                s1eVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            s1eVar.getClass();
                            q57.e0(mfe.w0).g2(s1eVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            s1eVar.setEmojiStatic(i5);
                        } else {
                            s1eVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            s1eVar.a(charSequence3, G.p);
                            break;
                        } else {
                            s1eVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        hod hodVar = (hod) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            hodVar.y = hodVar.getDefaultImageLeft();
                            hodVar.s = hodVar.c(false);
                            i5b i5bVar = hodVar.a;
                            i5bVar.l(charSequence4, false);
                            i5bVar.i(null);
                            ip ipVar = hodVar.c;
                            hodVar.V = null;
                            ipVar.c(null, false, true);
                            hodVar.h.setVisibility(8);
                            ipVar.setVisibility(8);
                            hodVar.d.setVisibility(8);
                            tj9 tj9Var = hodVar.e;
                            tj9Var.setVisibility(8);
                            tj9Var.setPadding(0, an.M(7.0f), 0, 0);
                            hodVar.r = J;
                            hodVar.setWillNotDraw(!J);
                            Switch r0 = hodVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            hodVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            hodVar.y = hodVar.getDefaultImageLeft();
                            hodVar.s = hodVar.c(false);
                            i5b i5bVar2 = hodVar.a;
                            i5bVar2.l(charSequence5, false);
                            i5bVar2.i(null);
                            ip ipVar2 = hodVar.c;
                            hodVar.V = null;
                            ipVar2.c(null, false, true);
                            hodVar.h.setVisibility(8);
                            ipVar2.setVisibility(8);
                            hodVar.d.setVisibility(8);
                            tj9 tj9Var2 = hodVar.e;
                            tj9Var2.setVisibility(8);
                            tj9Var2.setPadding(0, an.M(7.0f), 0, 0);
                            hodVar.r = J;
                            hodVar.setWillNotDraw(!J);
                            Switch r02 = hodVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            hodVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    hodVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        hodVar.k(charSequence6, J);
                                    } else {
                                        hodVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                hodVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    hodVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    hodVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = ord.k6;
                            hodVar.g(i9, i9);
                        } else if (G.s) {
                            hodVar.g(ord.k7, ord.j7);
                        } else {
                            hodVar.g(ord.g6, ord.A6);
                        }
                        hodVar.h(45, G.u, true);
                        hodVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        lod lodVar = (lod) view;
                        if (lodVar.b == G.d) {
                            lodVar.setChecked(G.e);
                        }
                        lodVar.e(null, G.g);
                        lodVar.f(G.m, G.e, J);
                        lodVar.b = G.d;
                        if (i4 == 9) {
                            qsd.h(G.e ? ord.Z5 : ord.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        p48 p48Var = (p48) view;
                        CharSequence charSequence9 = G.n;
                        p48Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((p48) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            xod xodVar2 = (xod) view;
                            if (TextUtils.isEmpty(G.m)) {
                                xodVar2.setFixedSize(i4 == 8 ? e38.w3 : 12);
                                xodVar2.setText("");
                            } else {
                                xodVar2.setFixedSize(0);
                                xodVar2.setText(G.m);
                            }
                            if (G.r) {
                                xodVar2.setTextGravity(17);
                                xodVar2.getTextView().setWidth(Math.min(ns5.a(xodVar2.getText(), xodVar2.getTextView().getPaint()), an.q.x - an.M(60.0f)));
                                xodVar2.getTextView().setPadding(0, an.M(17.0f), 0, an.M(17.0f));
                                xodVar = xodVar2;
                            } else {
                                xodVar2.setTextGravity(8388611);
                                xodVar2.getTextView().setMinWidth(0);
                                xodVar2.getTextView().setMaxWidth(an.q.x);
                                xodVar2.getTextView().setPadding(0, an.M(10.0f), 0, an.M(17.0f));
                                xodVar = xodVar2;
                            }
                        } else if (i4 == 38) {
                            up2 up2Var = (up2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            up2Var.a.setText(charSequence10);
                            View view5 = up2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(d93.h).start();
                            if (G.r) {
                                up2Var.setColor(ord.k6);
                                xodVar = up2Var;
                            } else if (G.s) {
                                up2Var.setColor(ord.j7);
                                xodVar = up2Var;
                            } else {
                                up2Var.setColor(ord.A6);
                                xodVar = up2Var;
                            }
                        } else {
                            xodVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!oo9Var.h1()) {
                            Drawable X0 = ord.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, ord.u0(ord.V6, krdVar));
                            if (!this.n) {
                                xodVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = ord.c5;
                                xodVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == ord.u0(i10, krdVar) ? new vde(i10, krdVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            xodVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        jm3 jm3Var = (jm3) view;
                        int i11 = jm3Var.a;
                        TextView textView = jm3Var.b;
                        TextView textView2 = jm3Var.c;
                        RadioButton radioButton = jm3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            jm3Var.a(G.g, true);
                        } else {
                            jm3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            jm3Var.e = J;
                            jm3Var.b();
                            jm3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            jm3Var.e = J;
                            jm3Var.b();
                            jm3Var.setWillNotDraw(!J);
                        }
                        jm3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        jfe jfeVar = (jfe) view;
                        jfeVar.g(i3, G, J);
                        if (i4 == 12) {
                            jfeVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        jfe jfeVar2 = (jfe) view;
                        jfeVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        jfeVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        jfeVar2.setAddButtonVisible(!G.e);
                        jfeVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        e6b e6bVar = (e6b) view;
                        e6bVar.b(G.A, null, G.q);
                        e6bVar.setMinAllowedIndex((int) G.C);
                        e6bVar.setCallback(new ryb((Object) G, (byte) 16));
                        break;
                    case 15:
                        g6b g6bVar = (g6b) view;
                        g6bVar.d(G.A, (f6b) G.H, G.D);
                        g6bVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        ki9 ki9Var = (ki9) view;
                        ki9Var.d.a(G.e, false);
                        ki9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof oi9) {
                            ki9Var.a((oi9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        ji9 ji9Var = (ji9) view;
                        ji9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof oi9) {
                            oi9 oi9Var = (oi9) obj4;
                            je0 je0Var = ji9Var.a;
                            int[] iArr = ji9Var.r;
                            TextView textView3 = ji9Var.d;
                            ImageReceiver imageReceiver2 = ji9Var.b;
                            int i12 = mfe.w0;
                            ji9Var.c.setText(kq7.w1(i12).E1(mfe.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            vh7 vh7Var = oi9Var.e;
                            if (vh7Var != null) {
                                spannableStringBuilder.append(p24.m(vh7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (oi9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = an.q.x - an.M(80.0f);
                                int a = oi9Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + an.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia q1 = vh7.q1(oi9Var.e);
                            if (q1 != null) {
                                TLRPC.Photo photo = q1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = hk4.y(photo.sizes, an.M(36.0f), true, null, true);
                                    oz5 f = oz5.f(y, q1.photo);
                                    vh7 vh7Var2 = oi9Var.e;
                                    imageReceiver2.b0(f, "36_36", vh7Var2.I1, y == null ? 0L : y.size, null, vh7Var2, 0);
                                    imageReceiver2.p0(an.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = q1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = hk4.y(document2.thumbs, an.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = q1.document;
                                        if (y2 == null) {
                                            oz5 b2 = oz5.b(document3);
                                            j = q1.document.size;
                                            str2 = "g";
                                            oz5Var = b2;
                                        } else {
                                            oz5 f2 = oz5.f(y2, document3);
                                            j = y2.size;
                                            oz5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        vh7 vh7Var3 = oi9Var.e;
                                        imageReceiver3.b0(oz5Var, str2, vh7Var3.I1, j5, null, vh7Var3, 0);
                                        imageReceiver3.p0(an.M(6.0f));
                                    }
                                }
                                ji9Var.s = J;
                                ji9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            je0Var.q(mfe.h(i12).f());
                            imageReceiver.T(mfe.h(i12).f(), je0Var, null);
                            imageReceiver.p0(an.M(56.0f));
                            ji9Var.s = J;
                            ji9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        dlb dlbVar = (dlb) view;
                        int i14 = G.A;
                        rkb rkbVar = (rkb) G.H;
                        sr1 sr1Var = new sr1(this, G, b);
                        dlbVar.y = i14;
                        dlbVar.H = sr1Var;
                        dlbVar.e(rkbVar, false);
                        break;
                    case 24:
                        ((hm1) view).set((gm1) G.H);
                        break;
                    case 25:
                        im1 im1Var = (im1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        zn znVar = im1Var.b;
                        krd krdVar2 = im1Var.a;
                        TextView textView4 = im1Var.c;
                        TextView textView5 = im1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(qo6.M0(2131747989, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(qo6.M0(2131747992, null));
                                z = false;
                                lceVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                lceVar = G;
                                textView5.setText(qo6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(qo6.M0(2131747993, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            lceVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(qo6.M0(2131747990, null));
                                    textView5.setText(qo6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = lceVar;
                                break;
                            } else {
                                textView4.setText(qo6.M0(2131747991, null));
                                textView5.setText(qo6.Q(r4.from_date) + " - " + qo6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        qsd.X(textView5, z ? ord.j7 : ord.s6, krdVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) im1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        znVar.setText(jm1.L(spannableStringBuilder3, znVar.getPaint(), 1.1f, an.M(0.33f), false));
                        qsd.X(znVar, c < 0 ? ord.k7 : ord.f8, krdVar2);
                        im1Var.f = J;
                        im1Var.setWillNotDraw(!J);
                        G = lceVar;
                    case 27:
                        otb otbVar = (otb) view;
                        long j6 = otbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            otbVar.d(false, true);
                            otbVar.set(G.H);
                            otbVar.f.setVisibility(8);
                            otbVar.h.setVisibility(0);
                            otbVar.c(G.e, z7);
                            otbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        otbVar.d(false, true);
                        otbVar.set(G.H);
                        otbVar.f.setVisibility(8);
                        otbVar.h.setVisibility(0);
                        otbVar.c(G.e, z7);
                        otbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            qsd.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            qsd.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((ude) view).setHeight(G.A);
                        break;
                    case 29:
                        f71 f71Var = (f71) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof g71) {
                            i5b i5bVar3 = f71Var.c;
                            x8b x8bVar = f71Var.b;
                            f71Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((g71) obj6).a;
                            f71Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            i5b i5bVar4 = f71Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = f71Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                l71[] l71VarArr = l71.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                i5bVar4.l(str4, false);
                            } else {
                                i5bVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(f71Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = f71Var.f;
                            q57.i(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = p24.m(spannableStringBuilder4, x8bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            vh7.O5(m, f71Var.f.entities, x8bVar.getPaint().getFontMetricsInt(), false);
                            x8bVar.setText(m);
                            int i15 = f71Var.f.views;
                            if (i15 == 0) {
                                i5bVar3.l(qo6.a0(null, null, 2131747796, new Object[0]), false);
                            } else {
                                i5bVar3.l(qo6.G(i15, "Clicks", new Object[0]), false);
                            }
                            i5bVar3.requestLayout();
                            f71Var.invalidate();
                            break;
                        }
                        break;
                    case e38.S /* 30 */:
                        mpd mpdVar = (mpd) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        mpdVar.b.l(charSequence14, false);
                        mpdVar.a.setImageResource(i16);
                        mpdVar.setDivider(J);
                        qsd.h(ord.b5, this.S, mpdVar);
                        break;
                    case 31:
                        mh5 mh5Var = (mh5) view;
                        if (!TextUtils.equals(mh5Var.getText(), G.m)) {
                            mh5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            mh5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        pc9 pc9Var = (pc9) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = qo6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof qhe) {
                                }
                                pc9Var.F0 = z8;
                                pc9Var.G0 = r11;
                                pc9Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                pc9Var.t(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                pc9Var.s(G.e, false);
                                pc9Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof qhe) {
                            }
                            pc9Var.F0 = z82;
                            pc9Var.G0 = r11;
                            pc9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            pc9Var.t(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            pc9Var.s(G.e, false);
                            pc9Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? zfe.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? yg2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!yg2.T(chat) || chat.megagroup) ? qo6.H(' ', "Members", chat.participants_count) : qo6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = zfe.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    qhe qheVar = obj822 instanceof qhe ? (qhe) obj822 : null;
                                    pc9Var.F0 = z822;
                                    pc9Var.G0 = qheVar;
                                    pc9Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    pc9Var.t(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    pc9Var.s(G.e, false);
                                    pc9Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof qhe) {
                            }
                            pc9Var.F0 = z8222;
                            pc9Var.G0 = qheVar;
                            pc9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            pc9Var.t(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            pc9Var.s(G.e, false);
                            pc9Var.P = J;
                        }
                        break;
                    case 33:
                        vl3 vl3Var = (vl3) view;
                        Object obj9 = G.H;
                        vh7 vh7Var4 = obj9 instanceof vh7 ? (vh7) obj9 : null;
                        vl3Var.w2 = J;
                        if (vh7Var4 != null) {
                            vl3Var.b0(vh7.E0(vh7Var4.k), vh7Var4, vh7Var4.k.date, false, false);
                            break;
                        } else {
                            vl3Var.b0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((it4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        al2 al2Var = (al2) view;
                        al2Var.setPad(G.i);
                        al2Var.e(G.m, "", G.e, J, al2Var.a == G.d);
                        al2Var.a = G.d;
                        al2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            zk2 zk2Var = al2Var.w;
                            if (zk2Var != null) {
                                ip ipVar3 = (ip) zk2Var.c;
                                ipVar3.a();
                                ipVar3.setText(charSequence16);
                                View view6 = zk2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(d93.h).start();
                                if (onClickListener != null) {
                                    zk2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        al2 al2Var2 = (al2) view;
                        al2Var2.setPad(G.i);
                        al2Var2.setUserOrChat((TLObject) G.H);
                        al2Var2.c(G.e, al2Var2.a == G.d);
                        al2Var2.a = G.d;
                        al2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        kod kodVar = (kod) view;
                        kodVar.d(G.m.toString(), G.e, J, kodVar.a == G.d);
                        kodVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = kodVar.getCheckBox();
                        int i17 = G.A == 0 ? ord.G6 : ord.l7;
                        int i18 = ord.H6;
                        int i19 = ord.X5;
                        checkBox.d(i17, i18, i19, i19);
                        kodVar.a = G.d;
                        kodVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                kodVar.a(new rud((Object) G, (Object) kodVar, (byte) 23), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = kodVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        or5 or5Var2 = (or5) view;
                        or5Var2.c(G.p, or5Var2.a == G.d);
                        or5Var2.a = G.d;
                        break;
                    case 43:
                        fqd fqdVar = (fqd) view;
                        fqdVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                fqdVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                fqdVar.b(charSequence17, J);
                            }
                        }
                        fqdVar.setIcon(G.k);
                        break;
                    case 44:
                        ((wj9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                kce I = lce.I(i4);
                if (I != null) {
                    I.b(pp9Var.a, G, J, this, oo9Var instanceof cee ? (cee) oo9Var : null);
                }
            }
            qhe qheVar2 = G.G;
            if (qheVar2 != null) {
                qheVar2.a(view);
            }
        }
    }

    @Override // to9
    public pp9 x(ViewGroup viewGroup, int i) {
        View up9Var;
        View or5Var;
        View or5Var2;
        lod lodVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? ord.b5 : ord.X5;
        oo9 oo9Var = this.d;
        krd krdVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    up9Var = new up9(context);
                    up9Var.setTag(-33024);
                    or5Var = up9Var;
                    break;
                case -4:
                case -1:
                    up9Var = new k79(context, (byte) 20);
                    if (i == -4) {
                        up9Var.setTag(-33024);
                    }
                    or5Var = up9Var;
                    break;
                case -3:
                    sde sdeVar = new sde(context);
                    sdeVar.a = 0;
                    or5Var = sdeVar;
                    break;
                case -2:
                    or5Var = new k79(context, b);
                    break;
                case 0:
                    if (!z) {
                        or5Var = new or5(context, krdVar);
                        break;
                    } else {
                        or5Var = new or5(this.e, ord.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    or5Var2 = new or5(this.e, ord.A6, 17, 15, false, this.x);
                    or5Var = or5Var2;
                    break;
                case 2:
                    or5Var = new s1e(context, krdVar);
                    break;
                case 3:
                    hod hodVar = new hod(context, krdVar);
                    hodVar.setCompactLayout(this.s);
                    or5Var = hodVar;
                    break;
                case 4:
                case 9:
                    lod lodVar2 = new lod(context, krdVar);
                    if (i == 9) {
                        lodVar2.setDrawCheckRipple(true);
                        lodVar = lodVar2;
                        lodVar.d(ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
                        lodVar.setTypeface(an.o());
                        lodVar.setHeight(56);
                    } else {
                        lodVar = lodVar2;
                    }
                    or5Var = lodVar;
                    break;
                case 5:
                case 6:
                    or5Var = new p48(21, 60, this.x, this.e, i == 6);
                    break;
                case 7:
                case 8:
                default:
                    or5Var = new xod(context, krdVar);
                    break;
                case 10:
                    jm3 jm3Var = new jm3(context);
                    jm3Var.f = 23;
                    TextView textView = new TextView(context);
                    jm3Var.b = textView;
                    qsd.X(textView, ord.A6, null);
                    g19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                    boolean z2 = qo6.a0;
                    jm3Var.addView(textView, tzg.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    jm3Var.c = textView2;
                    qsd.X(textView2, ord.C6, null);
                    g19.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((qo6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    jm3Var.addView(textView2, tzg.d(-2, -1.0f, (qo6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    jm3Var.d = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    qsd.O(radioButton, ord.a7, ord.b7, null);
                    jm3Var.addView(radioButton, tzg.d(22, 22.0f, (qo6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    jm3Var.b();
                    jm3Var.setHorizontalPadding(21);
                    or5Var = jm3Var;
                    break;
                case 11:
                case 12:
                    jfe jfeVar = new jfe(context, 6, i != 12 ? 0 : 3, false);
                    jfeVar.setSelfAsSavedMessages(true);
                    or5Var = jfeVar;
                    break;
                case 13:
                    or5Var2 = new jfe(6, 0, null, this.e, false, true);
                    or5Var = or5Var2;
                    break;
                case 14:
                    or5Var = new e6b(context, krdVar);
                    break;
                case 15:
                    or5Var = new g6b(context, krdVar);
                    break;
                case 16:
                    or5Var = new ki9(krdVar, context, this.Q != null);
                    break;
                case 17:
                    or5Var = new ji9(context, krdVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new fi0((krd) null);
                    }
                    view = new dlb(this.e, this.f, i - 18, this.I, this.h);
                    or5Var = view;
                    break;
                case 24:
                    or5Var = new hm1(context, krdVar);
                    break;
                case 25:
                    or5Var = new im1(context, krdVar);
                    break;
                case 26:
                    or5 or5Var3 = new or5(this.e, ord.A6, 23, 20, 0, false, false, this.x);
                    or5Var3.setTextSize(20.0f);
                    or5Var = or5Var3;
                    break;
                case 27:
                    otb otbVar = new otb(context, krdVar);
                    otbVar.d(false, false);
                    or5Var = otbVar;
                    break;
                case 28:
                    up9Var = new ude(context);
                    up9Var.setTag(-33024);
                    or5Var = up9Var;
                    break;
                case 29:
                    or5Var = new f71(context, krdVar);
                    break;
                case e38.S /* 30 */:
                    or5Var = new mpd(context, krdVar);
                    break;
                case 31:
                    if (oo9Var != null && oo9Var.h1()) {
                        mh5 mh5Var = new mh5(28, krdVar, context);
                        mh5Var.setNoBackground(true);
                        or5Var = mh5Var;
                        break;
                    } else {
                        or5Var = new mh5(context, krdVar);
                        break;
                    }
                case 32:
                    or5Var = new pc9(context, null);
                    break;
                case 33:
                    or5Var = new vl3(context, true);
                    break;
                case 34:
                    it4 it4Var = new it4(context, krdVar);
                    it4Var.setIsSingleCell(true);
                    or5Var = it4Var;
                    break;
                case 35:
                case 36:
                case 37:
                case 41:
                    if (i != 35) {
                        if (i == 36) {
                            i2 = 6;
                        } else if (i == 37) {
                            i4 = 7;
                        } else if (i != 41) {
                            i2 = 0;
                        }
                        al2 al2Var = new al2(i2, 21, this.x, this.e, true);
                        al2Var.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                        view = al2Var;
                        or5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    al2 al2Var2 = new al2(i2, 21, this.x, this.e, true);
                    al2Var2.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                    view = al2Var2;
                    or5Var = view;
                case 38:
                    or5Var = new up2(context, krdVar);
                    break;
                case 39:
                case 40:
                    or5Var = new kod(context);
                    break;
                case 42:
                    or5Var = new or5(this.e, ord.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    or5Var = new fqd(0, krdVar, context);
                    break;
                case 44:
                    or5Var = new wj9(context, false);
                    break;
            }
        } else {
            kce I = lce.I(i);
            or5Var = I != null ? I.d(context, oo9Var, this.f, krdVar) : new View(context);
        }
        if (N(i)) {
            qsd.h(i3, this.S, or5Var);
        }
        return new yn9(or5Var);
    }

    @Override // to9
    public void y(pp9 pp9Var) {
        R(pp9Var, this.R);
        P(pp9Var);
    }
}
