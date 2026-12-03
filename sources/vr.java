// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vr extends sc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(ld2 ld2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        r87 r87Var;
        if (ld2Var != null) {
            sd2 sd2Var = ld2Var.yb;
            t87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ld2Var.V2(true);
                    rq9 rq9Var = messageObject.y2;
                    ArrayList arrayList2 = rq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) rq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((jsb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((jsb) arrayList2.get(size)).getY() + ld2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (r87Var = ld2Var.p3) == null) {
                        ld2Var.V2(true);
                        int i2 = ld2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = ld2Var.v1 ? dn9.w(10.0f, ld2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) ld2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = r87Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            q87 q87Var = (q87) arrayList.get(i3);
                            StaticLayout staticLayout = q87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = q87Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (q87Var.r(arrayList, sd2Var) + q87Var.f + q87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - q87Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + q87Var.r(arrayList, sd2Var) + w + q87Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // sc9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((as) obj).f3.size();
            case 1:
                return ((hc0) obj).f3.size() + 1;
            case 2:
                return ((j91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                v87 v87Var = ((p97) obj).r;
                if (v87Var == null) {
                    return 0;
                }
                return v87Var.f.size();
            default:
                return ((g98) obj).f.size();
        }
    }

    @Override // sc9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((hc0) obj).f3.size()) {
                    return 1L;
                }
                return ((gc0) r3.get(i)).a;
            case 2:
                j91 j91Var = (j91) obj;
                return ((j91Var.J - (i / 12)) * 100) + (j91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // sc9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((hc0) this.d).f3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0377  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], rub, stb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                zr zrVar = (zr) pd9Var.a;
                d66 d66Var = (d66) ((as) obj).f3.get(i);
                int i5 = zr.h;
                yr yrVar = zrVar.c;
                int i6 = d66Var.b;
                int i7 = d66Var.d;
                yrVar.setImageResource(i6);
                TextView textView = zrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!d66Var.e || ygc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(pf6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(pf6.M0(i7, null)));
                    mo2 mo2Var = new mo2(R.drawable.msg_mini_premiumlock, 0);
                    mo2Var.n = 1;
                    mo2Var.c(ol.M(13.0f));
                    spannableString.setSpan(mo2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = ol.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                zrVar.b(sye.a(d66Var), false);
                int M = ol.M(18.0f);
                int i8 = xtb.i6;
                vub.R(yrVar, xtb.i0(M, M, M, M, 0, xtb.w0(r12, i8, false), -16777216), r12, vub.M(i8), r12);
                yrVar.setForeground(d66Var.c);
                break;
            case 1:
                hc0 hc0Var = (hc0) obj;
                lc0 lc0Var = hc0Var.k3;
                ArrayList arrayList = hc0Var.f3;
                ic0 ic0Var = (ic0) pd9Var.a;
                if (pd9Var.f != 0) {
                    ic0Var.d = true;
                    i2 = ((e) lc0Var).currentAccount;
                    boolean z3 = !ygc.h(i2).p();
                    if (ic0Var.w != z3) {
                        ic0Var.w = z3;
                        ic0Var.invalidate();
                    }
                    ic0Var.a = hc0Var.j3;
                    z = hc0Var.h3 == 1;
                    if (ic0Var.c != z) {
                        ic0Var.c = z;
                        ic0Var.invalidate();
                        break;
                    }
                } else {
                    ic0Var.d = false;
                    gc0 gc0Var = (gc0) arrayList.get(i);
                    if (gc0Var.b) {
                        i3 = ((e) lc0Var).currentAccount;
                        if (!ygc.h(i3).p()) {
                            z2 = true;
                            if (ic0Var.w != z2) {
                                ic0Var.w = z2;
                                ic0Var.invalidate();
                            }
                            ic0Var.a = gc0Var;
                            z = hc0Var.h3 == ((gc0) arrayList.get(i)).a;
                            if (ic0Var.c == z) {
                                ic0Var.c = z;
                                ic0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (ic0Var.w != z2) {
                    }
                    ic0Var.a = gc0Var;
                    if (hc0Var.h3 == ((gc0) arrayList.get(i)).a) {
                    }
                    if (ic0Var.c == z) {
                    }
                }
                break;
            case 2:
                g91 g91Var = (g91) pd9Var.a;
                j91 j91Var = (j91) obj;
                int i9 = j91Var.J - (i / 12);
                int i10 = j91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = g91Var.b;
                SparseArray sparseArray2 = (SparseArray) j91Var.T.get((i9 * 100) + i10);
                j91 j91Var2 = g91Var.y;
                boolean z4 = (i9 == g91Var.b && i10 == g91Var.c) ? false : true;
                g91Var.b = i9;
                g91Var.c = i10;
                g91Var.n = sparseArray2;
                if (z4 && g91Var.r != null) {
                    for (int i12 = 0; i12 < g91Var.r.size(); i12++) {
                        ((ImageReceiver) g91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) g91Var.r.valueAt(i12)).p0(null);
                    }
                    g91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (g91Var.r == null) {
                        g91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (g91Var.r.get(keyAt, r4) == null && ((h91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(g91Var);
                            t87 t87Var = ((h91) sparseArray2.get(keyAt)).a;
                            if (t87Var != null) {
                                boolean t2 = t87Var.t2();
                                if (t87.K4(t87Var.k)) {
                                    TLRPC.Document F0 = t87Var.F0();
                                    TLRPC.PhotoSize x = qe4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, es7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (t87Var.I1 != null) {
                                            imageReceiver.d0(dr5.c(x2, F0), t2 ? "5_5_b" : "44_44", t87Var.I1, null, t87Var, 0);
                                        } else {
                                            imageReceiver.b0(dr5.c(x2, F0), t2 ? "5_5_b" : "44_44", dr5.c(x, F0), "b", null, t87Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = t87Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !t87Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = qe4.x(t87Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = qe4.x(t87Var.p0, es7.q5, false, x3, false);
                                        if (!t87Var.z0) {
                                            i4 = ((e) j91Var2).currentAccount;
                                            if (!ms3.q(i4).d(t87Var)) {
                                                BitmapDrawable bitmapDrawable2 = t87Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, t87Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, dr5.f(x3, t87Var.n0), "b", null, t87Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = t87Var.I1;
                                        TLObject tLObject = t87Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            dr5 f = dr5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = t87Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, t87Var, t87.R5(t87Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(dr5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", dr5.f(x3, t87Var.n0), "b", null, x4 != null ? x4.size : 0L, null, t87Var, t87.R5(t87Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(ol.M(22.0f));
                                g91Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                g91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                g91Var.e = (calendar.get(7) + 6) % 7;
                g91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = g91Var.d + g91Var.e;
                g91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                g91Var.a.l(pf6.e0(calendar.getTimeInMillis() / 1000, true), false);
                j91Var2.B0(g91Var, false);
                g91Var.c(j91Var.Q, j91Var.R);
                g91Var.b(1.0f);
                j91Var.B0(g91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                p97 p97Var = (p97) obj;
                ru ruVar = p97Var.f;
                int i16 = p97Var.a;
                v87 v87Var = p97Var.r;
                if (v87Var != null && pd9Var.f == 0) {
                    ld2 ld2Var = (ld2) pd9Var.a;
                    ld2Var.setInvalidateSpoilersParent(v87Var.i);
                    ld2Var.B3(ruVar.getMeasuredWidth(), ruVar.getMeasuredHeight());
                    int e1 = ld2Var.getMessageObject() != null ? ld2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        p97Var.d0.d.b((t87) p97Var.r.f.get(i));
                    }
                    t87 t87Var2 = (t87) p97Var.r.f.get(i);
                    v87 v87Var2 = p97Var.r;
                    ld2Var.z3(t87Var2, (o87) v87Var2.d.get(((t87) v87Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        ld2Var.setDelegate(new gl2((byte) 22));
                    }
                    if (p97Var.r.f.size() > 1) {
                        ld2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((t87) p97Var.r.f.get(i)).e1();
                        v87 v87Var3 = p97Var.r;
                        boolean z6 = v87Var3.g.get(((t87) v87Var3.f.get(i)).e1(), false);
                        ld2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) pd9Var.a;
                g98 g98Var = (g98) obj;
                textView2.setText((CharSequence) g98Var.f.get(i));
                textView2.setTextColor(i == g98Var.d ? g98Var.F : g98Var.E);
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                zr zrVar = new zr(context);
                Paint paint = new Paint(1);
                zrVar.a = paint;
                Paint paint2 = new Paint(1);
                zrVar.b = paint2;
                zrVar.setOrientation(1);
                zrVar.setWillNotDraw(false);
                yr yrVar = new yr(context);
                zrVar.c = yrVar;
                yrVar.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                zrVar.addView(yrVar, tye.r(58, 58, 1));
                TextView textView = new TextView(context);
                zrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(xtb.w0(null, xtb.G6, false));
                zrVar.addView(textView, tye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ol.M(0.5f)));
                paint2.setColor(-1);
                return new wb9(zrVar);
            case 1:
                hc0 hc0Var = (hc0) obj;
                return new wb9(new ic0(hc0Var.k3, hc0Var.getContext()));
            case 2:
                return new wb9(new g91((j91) obj, viewGroup.getContext()));
            case 3:
                return new wb9(((p72) obj).M);
            case 4:
                return new wb9(new tb((byte) 7, ((k92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                p97 p97Var = (p97) obj;
                v97 v97Var = p97Var.d0;
                n97 n97Var = new n97(this, context2, v97Var.x, p97Var.K, v97Var.G);
                n97Var.setClipChildren(false);
                n97Var.setClipToPadding(false);
                n97Var.setDelegate(new o97(this));
                return new wb9(n97Var);
            default:
                na6 na6Var = new na6(viewGroup.getContext(), null);
                na6Var.setGravity(17);
                na6Var.setTypeface(ol.o());
                na6Var.setTextSize(1, 14.0f);
                na6Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                na6Var.setEllipsize(TextUtils.TruncateAt.END);
                na6Var.setSingleLine();
                na6Var.setMaxLines(1);
                na6Var.setLayoutParams(new bd9(-2, ol.M(28.0f)));
                e5f.b(na6Var, 0.075f, 1.4f);
                return new wb9(na6Var);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                p97 p97Var = (p97) this.d;
                j97 j97Var = p97Var.e;
                v97 v97Var = p97Var.d0;
                if (p97Var.r != null && (i = p97Var.a) != 1) {
                    View view = pd9Var.a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        if (i != 0) {
                            ld2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            o87 c = p97Var.c(ld2Var.getMessageObject());
                            ld2Var.setDrawSelectionBackground(c == null);
                            ld2Var.o3(true, c == null, false);
                            x87 x87Var = v97Var.d;
                            if (!x87Var.i && x87Var.d != null && p97Var.d(ld2Var)) {
                                t87 messageObject = ld2Var.getMessageObject();
                                x87 x87Var2 = v97Var.d;
                                qv1 qv1Var = x87Var2.d;
                                if (qv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = x87Var2.e) < 0 || x87Var2.f <= i2)) {
                                    String str = qv1Var.i;
                                    int[] f = str == null ? null : vq9.f(messageObject, str, qv1Var.o);
                                    x87 x87Var3 = v97Var.d;
                                    if (f != null) {
                                        x87Var3.e = f[0];
                                        x87Var3.f = f[1];
                                    } else {
                                        x87Var3.e = 0;
                                        x87Var3.f = Math.min(zg7.s1(v97Var.x).l4.W1.f(), qv1.d(messageObject));
                                    }
                                }
                            }
                            x87 x87Var4 = v97Var.d;
                            if (!x87Var4.i && x87Var4.d != null && x87Var4.e >= 0 && p97Var.d(ld2Var) && !j97Var.w()) {
                                x87 x87Var5 = v97Var.d;
                                j97Var.Z(ld2Var, x87Var5.e, x87Var5.f);
                                if (p97Var.c0) {
                                    p97Var.M = D(ld2Var, v97Var.d.e, false);
                                    p97Var.N = D(ld2Var, v97Var.d.f, true);
                                    p97Var.O = true;
                                    p97Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(pd9 pd9Var, int i) {
    }

    private final void F(pd9 pd9Var, int i) {
    }
}
