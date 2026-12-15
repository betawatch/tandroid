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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class vjc extends oa {
    public wg0 F;
    public sjc J;
    public sjc K;
    public int L;
    public boolean M;
    public vmc N;
    public boolean O;
    public final gg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vmc w;
    public final cyb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public vjc(gg9 gg9Var, Context context, int i, int i2, boolean z, vmc vmcVar, cyb cybVar) {
        this.d = gg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vmcVar;
        this.x = cybVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        jic I = kic.I(i);
        return I != null && I.g();
    }

    @Override // fg9
    public boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        kic G = G(hh9Var.b());
        if (i >= 10000) {
            jic I = kic.I(i);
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
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                sjc sjcVar = (sjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(sjcVar.a, sjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final kic G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (kic) arrayList.get(i);
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            sjc sjcVar = (sjc) arrayList.get(i2);
            if (i >= sjcVar.a && i <= sjcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return gyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        kic G = G(i);
        kic G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        sjc sjcVar = this.K;
        if (sjcVar != null) {
            sjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        sjc sjcVar = new sjc();
        this.K = sjcVar;
        sjcVar.a = this.E.size();
        sjc sjcVar2 = this.K;
        sjcVar2.b = -1;
        this.I.add(sjcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        gg9 gg9Var = this.d;
        if (gg9Var != null && gg9Var.g1() && gg9Var.getSectionsDrawBackground()) {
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
            case uv7.S /* 30 */:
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
        gg9 gg9Var = this.d;
        if (gg9Var == null || !gg9Var.f0()) {
            Q(z);
        } else {
            gg9Var.post(new kc8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof zxb) {
            ((zxb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = izb.b;
            if (N(hh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? gyb.b5 : gyb.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        gg9 gg9Var = this.d;
        if (gg9Var == null || !gg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            vmc vmcVar = this.w;
            if (vmcVar != null) {
                vmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(hh9 hh9Var, boolean z) {
        if (hh9Var != null) {
            View view = hh9Var.a;
            int i = hh9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((ba9) view).setReorder(z);
            } else {
                jic I = kic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(hh9Var.b()));
                }
            }
        }
    }

    public final void S() {
        gg9 gg9Var = this.d;
        if (gg9Var != null) {
            ArrayList arrayList = gg9Var.L2;
            if (arrayList == null) {
                gg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                sjc sjcVar = (sjc) obj;
                gg9Var.L2.add(Long.valueOf(bm.x2(sjcVar.a, sjcVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.E;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.H.clear();
        this.I.clear();
        vmc vmcVar = this.w;
        if (vmcVar != null) {
            vmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        sjc sjcVar = this.J;
        if (sjcVar != null) {
            sjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            sjc sjcVar2 = this.J;
            if (sjcVar2.a == sjcVar2.b) {
                this.H.remove(sjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        sjc sjcVar = new sjc();
        this.J = sjcVar;
        sjcVar.a = this.E.size() + (this.G ? 1 : 0);
        sjc sjcVar2 = this.J;
        sjcVar2.b = -1;
        this.H.add(sjcVar2);
    }

    @Override // lg9
    public final int b() {
        return this.E.size();
    }

    @Override // lg9
    public final int d(int i) {
        kic G = G(i);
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(hh9 hh9Var, int i) {
        String str;
        qvb qvbVar;
        ImageReceiver imageReceiver;
        long j;
        vt5 vt5Var;
        String str2;
        kic kicVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        gg9 gg9Var = this.d;
        cyb cybVar = this.x;
        kic G = G(i);
        kic G2 = G(i + 1);
        kic G3 = G(i - 1);
        if (G != null) {
            int i4 = hh9Var.f;
            View view = hh9Var.a;
            boolean J = J(i);
            P(hh9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        mh9 mh9Var = (mh9) view;
                        if (mh9Var.getChildCount() != (G.c == null ? 0 : 1) || mh9Var.getChildAt(0) != G.c) {
                            mh9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.E2(view2);
                                mh9Var.addView(G.c, l3f.c(-1.0f, -1));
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
                                bm.E2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? l3f.c(G.A, -1) : l3f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        rjc rjcVar = (rjc) view;
                        rjcVar.setMinusHeight(G.A);
                        rjcVar.setMinusPadding(n4e.a(G.z, 1));
                        if (rjcVar.getChildCount() != (G.c == null ? 0 : 1) || rjcVar.getChildAt(0) != G.c) {
                            rjcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.E2(view4);
                                rjcVar.addView(G.c, l3f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        yl5 yl5Var = (yl5) view;
                        yl5Var.setText(G.m);
                        yl5Var.b(G.g);
                        break;
                    case 2:
                        c8c c8cVar = (c8c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                c8cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            c8cVar.getClass();
                            sy6.d0(ilc.t0).f2(c8cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            c8cVar.setEmojiStatic(i5);
                        } else {
                            c8cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            c8cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            c8cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        avb avbVar = (avb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            avbVar.y = avbVar.getDefaultImageLeft();
                            avbVar.s = avbVar.c(false);
                            yva yvaVar = avbVar.a;
                            yvaVar.l(charSequence4, false);
                            yvaVar.i(null);
                            jo joVar = avbVar.c;
                            avbVar.S = null;
                            joVar.c(null, false, true);
                            avbVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            avbVar.d.setVisibility(8);
                            jb9 jb9Var = avbVar.e;
                            jb9Var.setVisibility(8);
                            jb9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            avbVar.r = J;
                            avbVar.setWillNotDraw(!J);
                            Switch r0 = avbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            avbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            avbVar.y = avbVar.getDefaultImageLeft();
                            avbVar.s = avbVar.c(false);
                            yva yvaVar2 = avbVar.a;
                            yvaVar2.l(charSequence5, false);
                            yvaVar2.i(null);
                            jo joVar2 = avbVar.c;
                            avbVar.S = null;
                            joVar2.c(null, false, true);
                            avbVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            avbVar.d.setVisibility(8);
                            jb9 jb9Var2 = avbVar.e;
                            jb9Var2.setVisibility(8);
                            jb9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            avbVar.r = J;
                            avbVar.setWillNotDraw(!J);
                            Switch r02 = avbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            avbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    avbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        avbVar.k(charSequence6, J);
                                    } else {
                                        avbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                avbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    avbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    avbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = gyb.k6;
                            avbVar.g(i9, i9);
                        } else if (G.s) {
                            avbVar.g(gyb.k7, gyb.j7);
                        } else {
                            avbVar.g(gyb.g6, gyb.A6);
                        }
                        avbVar.h(45, G.u, true);
                        avbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        evb evbVar = (evb) view;
                        if (evbVar.b == G.d) {
                            evbVar.setChecked(G.e);
                        }
                        evbVar.e(null, G.g);
                        evbVar.f(G.m, G.e, J);
                        evbVar.b = G.d;
                        if (i4 == 9) {
                            izb.h(G.e ? gyb.Z5 : gyb.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        fx7 fx7Var = (fx7) view;
                        CharSequence charSequence9 = G.n;
                        fx7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((fx7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            qvb qvbVar2 = (qvb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                qvbVar2.setFixedSize(i4 == 8 ? uv7.w3 : 12);
                                qvbVar2.setText("");
                            } else {
                                qvbVar2.setFixedSize(0);
                                qvbVar2.setText(G.m);
                            }
                            if (G.r) {
                                qvbVar2.setTextGravity(17);
                                qvbVar2.getTextView().setWidth(Math.min(xm5.a(qvbVar2.getText(), qvbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                qvbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                qvbVar = qvbVar2;
                            } else {
                                qvbVar2.setTextGravity(8388611);
                                qvbVar2.getTextView().setMinWidth(0);
                                qvbVar2.getTextView().setMaxWidth(bm.q.x);
                                qvbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                qvbVar = qvbVar2;
                            }
                        } else if (i4 == 38) {
                            xn2 xn2Var = (xn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            xn2Var.a.setText(charSequence10);
                            View view5 = xn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h).start();
                            if (G.r) {
                                xn2Var.setColor(gyb.k6);
                                qvbVar = xn2Var;
                            } else if (G.s) {
                                xn2Var.setColor(gyb.j7);
                                qvbVar = xn2Var;
                            } else {
                                xn2Var.setColor(gyb.A6);
                                qvbVar = xn2Var;
                            }
                        } else {
                            qvbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!gg9Var.g1()) {
                            Drawable V0 = gyb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, gyb.u0(gyb.V6, cybVar));
                            if (!this.n) {
                                qvbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = gyb.c5;
                                qvbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == gyb.u0(i10, cybVar) ? new ujc(i10, cybVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            qvbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        yi3 yi3Var = (yi3) view;
                        int i11 = yi3Var.a;
                        TextView textView = yi3Var.b;
                        TextView textView2 = yi3Var.c;
                        RadioButton radioButton = yi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            yi3Var.a(G.g, true);
                        } else {
                            yi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            yi3Var.e = J;
                            yi3Var.b();
                            yi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            yi3Var.e = J;
                            yi3Var.b();
                            yi3Var.setWillNotDraw(!J);
                        }
                        yi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        elc elcVar = (elc) view;
                        elcVar.g(i3, G, J);
                        if (i4 == 12) {
                            elcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        elc elcVar2 = (elc) view;
                        elcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        elcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        elcVar2.setAddButtonVisible(!G.e);
                        elcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        swa swaVar = (swa) view;
                        swaVar.b(G.A, null, G.q);
                        swaVar.setMinAllowedIndex((int) G.C);
                        swaVar.setCallback(new h3c(G, (byte) 5));
                        break;
                    case 15:
                        uwa uwaVar = (uwa) view;
                        uwaVar.d(G.A, (twa) G.H, G.D);
                        uwaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        ba9 ba9Var = (ba9) view;
                        ba9Var.d.a(G.e, false);
                        ba9Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof fa9) {
                            ba9Var.a((fa9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        aa9 aa9Var = (aa9) view;
                        aa9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof fa9) {
                            fa9 fa9Var = (fa9) obj4;
                            ad0 ad0Var = aa9Var.a;
                            int[] iArr = aa9Var.r;
                            TextView textView3 = aa9Var.d;
                            ImageReceiver imageReceiver2 = aa9Var.b;
                            int i12 = ilc.t0;
                            aa9Var.c.setText(oj7.s1(i12).A1(ilc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            db7 db7Var = fa9Var.e;
                            if (db7Var != null) {
                                spannableStringBuilder.append(ry3.m(db7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (fa9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = fa9Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + bm.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = db7.n1(fa9Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.M(36.0f), true, null, true);
                                    vt5 f = vt5.f(x, n1.photo);
                                    db7 db7Var2 = fa9Var.e;
                                    imageReceiver2.c0(f, "36_36", db7Var2.I1, x == null ? 0L : x.size, null, db7Var2, 0);
                                    imageReceiver2.q0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = xf4.x(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            vt5 b2 = vt5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            vt5Var = b2;
                                        } else {
                                            vt5 f2 = vt5.f(x2, document3);
                                            j = x2.size;
                                            vt5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        db7 db7Var3 = fa9Var.e;
                                        imageReceiver3.c0(vt5Var, str2, db7Var3.I1, j5, null, db7Var3, 0);
                                        imageReceiver3.q0(bm.M(6.0f));
                                    }
                                }
                                aa9Var.s = J;
                                aa9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ad0Var.q(ilc.h(i12).f());
                            imageReceiver.U(ilc.h(i12).f(), ad0Var, null);
                            imageReceiver.q0(bm.M(56.0f));
                            aa9Var.s = J;
                            aa9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        tbb tbbVar = (tbb) view;
                        int i14 = G.A;
                        hbb hbbVar = (hbb) G.H;
                        eq1 eq1Var = new eq1(this, G, b);
                        tbbVar.y = i14;
                        tbbVar.E = eq1Var;
                        tbbVar.e(hbbVar, false);
                        break;
                    case 24:
                        ((tk1) view).set((sk1) G.H);
                        break;
                    case 25:
                        uk1 uk1Var = (uk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = uk1Var.b;
                        cyb cybVar2 = uk1Var.a;
                        TextView textView4 = uk1Var.c;
                        TextView textView5 = uk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ki6.M0(2131748066, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ki6.M0(2131748069, null));
                                z = false;
                                kicVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                kicVar = G;
                                textView5.setText(ki6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ki6.M0(2131748070, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            kicVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ki6.M0(2131748067, null));
                                    textView5.setText(ki6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = kicVar;
                                break;
                            } else {
                                textView4.setText(ki6.M0(2131748068, null));
                                textView5.setText(ki6.Q(r4.from_date) + " - " + ki6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        izb.X(textView5, z ? gyb.j7 : gyb.s6, cybVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) uk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(vk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        izb.X(anVar, c < 0 ? gyb.k7 : gyb.f8, cybVar2);
                        uk1Var.f = J;
                        uk1Var.setWillNotDraw(!J);
                        G = kicVar;
                    case 27:
                        ckb ckbVar = (ckb) view;
                        long j6 = ckbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            ckbVar.d(false, true);
                            ckbVar.set(G.H);
                            ckbVar.f.setVisibility(8);
                            ckbVar.h.setVisibility(0);
                            ckbVar.c(G.e, z7);
                            ckbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        ckbVar.d(false, true);
                        ckbVar.set(G.H);
                        ckbVar.f.setVisibility(8);
                        ckbVar.h.setVisibility(0);
                        ckbVar.c(G.e, z7);
                        ckbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            izb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            izb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((tjc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            yva yvaVar3 = u51Var.c;
                            nza nzaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            yva yvaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                yvaVar4.l(str4, false);
                            } else {
                                yvaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            sy6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = ry3.m(spannableStringBuilder4, nzaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            db7.E5(m, u51Var.f.entities, nzaVar.getPaint().getFontMetricsInt(), false);
                            nzaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                yvaVar3.l(ki6.a0(null, null, 2131747873, new Object[0]), false);
                            } else {
                                yvaVar3.l(ki6.G(i15, "Clicks", new Object[0]), false);
                            }
                            yvaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case uv7.S /* 30 */:
                        fwb fwbVar = (fwb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        fwbVar.b.l(charSequence14, false);
                        fwbVar.a.setImageResource(i16);
                        fwbVar.setDivider(J);
                        izb.h(gyb.b5, this.P, fwbVar);
                        break;
                    case 31:
                        yb5 yb5Var = (yb5) view;
                        if (!TextUtils.equals(yb5Var.getText(), G.m)) {
                            yb5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            yb5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        k49 k49Var = (k49) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ki6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof cnc) {
                                }
                                k49Var.C0 = z8;
                                k49Var.D0 = r11;
                                k49Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                k49Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                k49Var.y(G.e, false);
                                k49Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof cnc) {
                            }
                            k49Var.C0 = z82;
                            k49Var.D0 = r11;
                            k49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            k49Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            k49Var.y(G.e, false);
                            k49Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? wlc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!bf2.T(chat) || chat.megagroup) ? ki6.H(' ', "Members", chat.participants_count) : ki6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = wlc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    cnc cncVar = obj822 instanceof cnc ? (cnc) obj822 : null;
                                    k49Var.C0 = z822;
                                    k49Var.D0 = cncVar;
                                    k49Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    k49Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    k49Var.y(G.e, false);
                                    k49Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof cnc) {
                            }
                            k49Var.C0 = z8222;
                            k49Var.D0 = cncVar;
                            k49Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            k49Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            k49Var.y(G.e, false);
                            k49Var.M = J;
                        }
                        break;
                    case 33:
                        ki3 ki3Var = (ki3) view;
                        Object obj9 = G.H;
                        db7 db7Var4 = obj9 instanceof db7 ? (db7) obj9 : null;
                        ki3Var.s2 = J;
                        if (db7Var4 != null) {
                            ki3Var.d0(db7.B0(db7Var4.k), db7Var4, db7Var4.k.date, false, false);
                            break;
                        } else {
                            ki3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((ro4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        dj2 dj2Var = (dj2) view;
                        dj2Var.setPad(G.i);
                        dj2Var.e(G.m, "", G.e, J, dj2Var.a == G.d);
                        dj2Var.a = G.d;
                        dj2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            cj2 cj2Var = dj2Var.w;
                            if (cj2Var != null) {
                                jo joVar3 = (jo) cj2Var.c;
                                joVar3.a();
                                joVar3.setText(charSequence16);
                                View view6 = cj2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h).start();
                                if (onClickListener != null) {
                                    cj2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        dj2 dj2Var2 = (dj2) view;
                        dj2Var2.setPad(G.i);
                        dj2Var2.setUserOrChat((TLObject) G.H);
                        dj2Var2.c(G.e, dj2Var2.a == G.d);
                        dj2Var2.a = G.d;
                        dj2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        dvb dvbVar = (dvb) view;
                        dvbVar.d(G.m.toString(), G.e, J, dvbVar.a == G.d);
                        dvbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = dvbVar.getCheckBox();
                        int i17 = G.A == 0 ? gyb.G6 : gyb.l7;
                        int i18 = gyb.H6;
                        int i19 = gyb.X5;
                        checkBox.d(i17, i18, i19, i19);
                        dvbVar.a = G.d;
                        dvbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                dvbVar.a(new cpb((Object) G, (Object) dvbVar, (byte) 29), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = dvbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        yl5 yl5Var2 = (yl5) view;
                        yl5Var2.c(G.p, yl5Var2.a == G.d);
                        yl5Var2.a = G.d;
                        break;
                    case 43:
                        ywb ywbVar = (ywb) view;
                        ywbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                ywbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                ywbVar.b(charSequence17, J);
                            }
                        }
                        ywbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((mb9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                jic I = kic.I(i4);
                if (I != null) {
                    I.b(hh9Var.a, G, J, this, gg9Var instanceof akc ? (akc) gg9Var : null);
                }
            }
            cnc cncVar2 = G.G;
            if (cncVar2 != null) {
                cncVar2.a(view);
            }
        }
    }

    @Override // lg9
    public hh9 x(ViewGroup viewGroup, int i) {
        View mh9Var;
        View yl5Var;
        View yl5Var2;
        evb evbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? gyb.b5 : gyb.X5;
        gg9 gg9Var = this.d;
        cyb cybVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    mh9Var = new mh9(context);
                    mh9Var.setTag(-33024);
                    yl5Var = mh9Var;
                    break;
                case -4:
                case -1:
                    mh9Var = new m09(context, (byte) 20);
                    if (i == -4) {
                        mh9Var.setTag(-33024);
                    }
                    yl5Var = mh9Var;
                    break;
                case -3:
                    rjc rjcVar = new rjc(context);
                    rjcVar.a = 0;
                    yl5Var = rjcVar;
                    break;
                case -2:
                    yl5Var = new m09(context, b);
                    break;
                case 0:
                    if (!z) {
                        yl5Var = new yl5(context, cybVar);
                        break;
                    } else {
                        yl5Var = new yl5(this.e, gyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    yl5Var2 = new yl5(this.e, gyb.A6, 17, 15, false, this.x);
                    yl5Var = yl5Var2;
                    break;
                case 2:
                    yl5Var = new c8c(context, cybVar);
                    break;
                case 3:
                    avb avbVar = new avb(context, cybVar);
                    avbVar.setCompactLayout(this.s);
                    yl5Var = avbVar;
                    break;
                case 4:
                case 9:
                    evb evbVar2 = new evb(context, cybVar);
                    if (i == 9) {
                        evbVar2.setDrawCheckRipple(true);
                        evbVar = evbVar2;
                        evbVar.d(gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
                        evbVar.setTypeface(bm.o());
                        evbVar.setHeight(56);
                    } else {
                        evbVar = evbVar2;
                    }
                    yl5Var = evbVar;
                    break;
                case 5:
                case 6:
                    yl5Var = new fx7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    yl5Var = new qvb(context, cybVar);
                    break;
                case 10:
                    yi3 yi3Var = new yi3(context);
                    yi3Var.f = 23;
                    TextView textView = new TextView(context);
                    yi3Var.b = textView;
                    izb.X(textView, gyb.A6, null);
                    ft8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                    boolean z2 = ki6.a0;
                    yi3Var.addView(textView, l3f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    yi3Var.c = textView2;
                    izb.X(textView2, gyb.C6, null);
                    ft8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ki6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    yi3Var.addView(textView2, l3f.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    yi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    izb.O(radioButton, gyb.a7, gyb.b7, null);
                    yi3Var.addView(radioButton, l3f.d(22, 22.0f, (ki6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    yi3Var.b();
                    yi3Var.setHorizontalPadding(21);
                    yl5Var = yi3Var;
                    break;
                case 11:
                case 12:
                    elc elcVar = new elc(context, 6, i != 12 ? 0 : 3, false);
                    elcVar.setSelfAsSavedMessages(true);
                    yl5Var = elcVar;
                    break;
                case 13:
                    yl5Var2 = new elc(6, 0, null, this.e, false, true);
                    yl5Var = yl5Var2;
                    break;
                case 14:
                    yl5Var = new swa(context, cybVar);
                    break;
                case 15:
                    yl5Var = new uwa(context, cybVar);
                    break;
                case 16:
                    yl5Var = new ba9(cybVar, context, this.N != null);
                    break;
                case 17:
                    yl5Var = new aa9(context, cybVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((cyb) null);
                    }
                    view = new tbb(this.e, this.f, i - 18, this.F, this.h);
                    yl5Var = view;
                    break;
                case 24:
                    yl5Var = new tk1(context, cybVar);
                    break;
                case 25:
                    yl5Var = new uk1(context, cybVar);
                    break;
                case 26:
                    yl5 yl5Var3 = new yl5(this.e, gyb.A6, 23, 20, 0, false, false, this.x);
                    yl5Var3.setTextSize(20.0f);
                    yl5Var = yl5Var3;
                    break;
                case 27:
                    ckb ckbVar = new ckb(context, cybVar);
                    ckbVar.d(false, false);
                    yl5Var = ckbVar;
                    break;
                case 28:
                    mh9Var = new tjc(context);
                    mh9Var.setTag(-33024);
                    yl5Var = mh9Var;
                    break;
                case 29:
                    yl5Var = new u51(context, cybVar);
                    break;
                case uv7.S /* 30 */:
                    yl5Var = new fwb(context, cybVar);
                    break;
                case 31:
                    if (gg9Var != null && gg9Var.g1()) {
                        yb5 yb5Var = new yb5(28, cybVar, context);
                        yb5Var.setNoBackground(true);
                        yl5Var = yb5Var;
                        break;
                    } else {
                        yl5Var = new yb5(context, cybVar);
                        break;
                    }
                case 32:
                    yl5Var = new k49(context, null);
                    break;
                case 33:
                    yl5Var = new ki3(context, true);
                    break;
                case 34:
                    ro4 ro4Var = new ro4(context, cybVar);
                    ro4Var.setIsSingleCell(true);
                    yl5Var = ro4Var;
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
                        dj2 dj2Var = new dj2(this.e, i2, 21, true, this.x);
                        dj2Var.getCheckBoxRound().b(gyb.P6, gyb.a7, gyb.e7);
                        view = dj2Var;
                        yl5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    dj2 dj2Var2 = new dj2(this.e, i2, 21, true, this.x);
                    dj2Var2.getCheckBoxRound().b(gyb.P6, gyb.a7, gyb.e7);
                    view = dj2Var2;
                    yl5Var = view;
                case 38:
                    yl5Var = new xn2(context, cybVar);
                    break;
                case 39:
                case 40:
                    yl5Var = new dvb(context);
                    break;
                case 42:
                    yl5Var = new yl5(this.e, gyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    yl5Var = new ywb(0, cybVar, context);
                    break;
                case 44:
                    yl5Var = new mb9(context, false);
                    break;
            }
        } else {
            jic I = kic.I(i);
            yl5Var = I != null ? I.d(context, gg9Var, this.f, cybVar) : new View(context);
        }
        if (N(i)) {
            izb.h(i3, this.P, yl5Var);
        }
        return new qf9(yl5Var);
    }

    @Override // lg9
    public void y(hh9 hh9Var) {
        R(hh9Var, this.O);
        P(hh9Var);
    }
}
