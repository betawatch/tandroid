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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vr extends rc9 {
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
        q87 q87Var;
        if (ld2Var != null) {
            sd2 sd2Var = ld2Var.yb;
            s87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ld2Var.V2(true);
                    qq9 qq9Var = messageObject.y2;
                    ArrayList arrayList2 = qq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) qq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((isb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((isb) arrayList2.get(size)).getY() + ld2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (q87Var = ld2Var.p3) == null) {
                        ld2Var.V2(true);
                        int i2 = ld2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = ld2Var.v1 ? cn9.w(10.0f, ld2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) ld2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = q87Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            p87 p87Var = (p87) arrayList.get(i3);
                            StaticLayout staticLayout = p87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = p87Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (p87Var.r(arrayList, sd2Var) + p87Var.f + p87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - p87Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + p87Var.r(arrayList, sd2Var) + w + p87Var.f;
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

    @Override // rc9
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
                u87 u87Var = ((o97) obj).r;
                if (u87Var == null) {
                    return 0;
                }
                return u87Var.f.size();
            default:
                return ((f98) obj).f.size();
        }
    }

    @Override // rc9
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

    @Override // rc9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], qub, rtb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
                zr zrVar = (zr) od9Var.a;
                c66 c66Var = (c66) ((as) obj).f3.get(i);
                int i5 = zr.h;
                yr yrVar = zrVar.c;
                int i6 = c66Var.b;
                int i7 = c66Var.d;
                yrVar.setImageResource(i6);
                TextView textView = zrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!c66Var.e || xgc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(of6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(of6.M0(i7, null)));
                    mo2 mo2Var = new mo2(R.drawable.msg_mini_premiumlock, 0);
                    mo2Var.n = 1;
                    mo2Var.c(ol.M(13.0f));
                    spannableString.setSpan(mo2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = ol.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                zrVar.b(rye.a(c66Var), false);
                int M = ol.M(18.0f);
                int i8 = wtb.i6;
                uub.R(yrVar, wtb.i0(M, M, M, M, 0, wtb.w0(r12, i8, false), -16777216), r12, uub.M(i8), r12);
                yrVar.setForeground(c66Var.c);
                break;
            case 1:
                hc0 hc0Var = (hc0) obj;
                lc0 lc0Var = hc0Var.k3;
                ArrayList arrayList = hc0Var.f3;
                ic0 ic0Var = (ic0) od9Var.a;
                if (od9Var.f != 0) {
                    ic0Var.d = true;
                    i2 = ((e) lc0Var).currentAccount;
                    boolean z3 = !xgc.h(i2).p();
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
                        if (!xgc.h(i3).p()) {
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
                g91 g91Var = (g91) od9Var.a;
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
                            s87 s87Var = ((h91) sparseArray2.get(keyAt)).a;
                            if (s87Var != null) {
                                boolean t2 = s87Var.t2();
                                if (s87.K4(s87Var.k)) {
                                    TLRPC.Document F0 = s87Var.F0();
                                    TLRPC.PhotoSize x = pe4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = pe4.x(F0.thumbs, ds7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (s87Var.I1 != null) {
                                            imageReceiver.d0(cr5.c(x2, F0), t2 ? "5_5_b" : "44_44", s87Var.I1, null, s87Var, 0);
                                        } else {
                                            imageReceiver.b0(cr5.c(x2, F0), t2 ? "5_5_b" : "44_44", cr5.c(x, F0), "b", null, s87Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = s87Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !s87Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = pe4.x(s87Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = pe4.x(s87Var.p0, ds7.q5, false, x3, false);
                                        if (!s87Var.z0) {
                                            i4 = ((e) j91Var2).currentAccount;
                                            if (!ms3.q(i4).d(s87Var)) {
                                                BitmapDrawable bitmapDrawable2 = s87Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, s87Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, cr5.f(x3, s87Var.n0), "b", null, s87Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = s87Var.I1;
                                        TLObject tLObject = s87Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            cr5 f = cr5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = s87Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, s87Var, s87.R5(s87Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(cr5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", cr5.f(x3, s87Var.n0), "b", null, x4 != null ? x4.size : 0L, null, s87Var, s87.R5(s87Var.k) ? 2 : 1);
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
                g91Var.a.l(of6.e0(calendar.getTimeInMillis() / 1000, true), false);
                j91Var2.B0(g91Var, false);
                g91Var.c(j91Var.Q, j91Var.R);
                g91Var.b(1.0f);
                j91Var.B0(g91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                o97 o97Var = (o97) obj;
                ru ruVar = o97Var.f;
                int i16 = o97Var.a;
                u87 u87Var = o97Var.r;
                if (u87Var != null && od9Var.f == 0) {
                    ld2 ld2Var = (ld2) od9Var.a;
                    ld2Var.setInvalidateSpoilersParent(u87Var.i);
                    ld2Var.B3(ruVar.getMeasuredWidth(), ruVar.getMeasuredHeight());
                    int e1 = ld2Var.getMessageObject() != null ? ld2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        o97Var.d0.d.b((s87) o97Var.r.f.get(i));
                    }
                    s87 s87Var2 = (s87) o97Var.r.f.get(i);
                    u87 u87Var2 = o97Var.r;
                    ld2Var.z3(s87Var2, (n87) u87Var2.d.get(((s87) u87Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        ld2Var.setDelegate(new gl2((byte) 22));
                    }
                    if (o97Var.r.f.size() > 1) {
                        ld2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((s87) o97Var.r.f.get(i)).e1();
                        u87 u87Var3 = o97Var.r;
                        boolean z6 = u87Var3.g.get(((s87) u87Var3.f.get(i)).e1(), false);
                        ld2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) od9Var.a;
                f98 f98Var = (f98) obj;
                textView2.setText((CharSequence) f98Var.f.get(i));
                textView2.setTextColor(i == f98Var.d ? f98Var.F : f98Var.E);
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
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
                zrVar.addView(yrVar, sye.r(58, 58, 1));
                TextView textView = new TextView(context);
                zrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(wtb.w0(null, wtb.G6, false));
                zrVar.addView(textView, sye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ol.M(0.5f)));
                paint2.setColor(-1);
                return new vb9(zrVar);
            case 1:
                hc0 hc0Var = (hc0) obj;
                return new vb9(new ic0(hc0Var.k3, hc0Var.getContext()));
            case 2:
                return new vb9(new g91((j91) obj, viewGroup.getContext()));
            case 3:
                return new vb9(((p72) obj).M);
            case 4:
                return new vb9(new tb((byte) 7, ((k92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                o97 o97Var = (o97) obj;
                u97 u97Var = o97Var.d0;
                m97 m97Var = new m97(this, context2, u97Var.x, o97Var.K, u97Var.G);
                m97Var.setClipChildren(false);
                m97Var.setClipToPadding(false);
                m97Var.setDelegate(new n97(this));
                return new vb9(m97Var);
            default:
                ma6 ma6Var = new ma6(viewGroup.getContext(), null);
                ma6Var.setGravity(17);
                ma6Var.setTypeface(ol.o());
                ma6Var.setTextSize(1, 14.0f);
                ma6Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                ma6Var.setEllipsize(TextUtils.TruncateAt.END);
                ma6Var.setSingleLine();
                ma6Var.setMaxLines(1);
                ma6Var.setLayoutParams(new ad9(-2, ol.M(28.0f)));
                d5f.b(ma6Var, 0.075f, 1.4f);
                return new vb9(ma6Var);
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                o97 o97Var = (o97) this.d;
                i97 i97Var = o97Var.e;
                u97 u97Var = o97Var.d0;
                if (o97Var.r != null && (i = o97Var.a) != 1) {
                    View view = od9Var.a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        if (i != 0) {
                            ld2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            n87 c = o97Var.c(ld2Var.getMessageObject());
                            ld2Var.setDrawSelectionBackground(c == null);
                            ld2Var.o3(true, c == null, false);
                            w87 w87Var = u97Var.d;
                            if (!w87Var.i && w87Var.d != null && o97Var.d(ld2Var)) {
                                s87 messageObject = ld2Var.getMessageObject();
                                w87 w87Var2 = u97Var.d;
                                qv1 qv1Var = w87Var2.d;
                                if (qv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = w87Var2.e) < 0 || w87Var2.f <= i2)) {
                                    String str = qv1Var.i;
                                    int[] f = str == null ? null : uq9.f(messageObject, str, qv1Var.o);
                                    w87 w87Var3 = u97Var.d;
                                    if (f != null) {
                                        w87Var3.e = f[0];
                                        w87Var3.f = f[1];
                                    } else {
                                        w87Var3.e = 0;
                                        w87Var3.f = Math.min(yg7.s1(u97Var.x).l4.X1.f(), qv1.d(messageObject));
                                    }
                                }
                            }
                            w87 w87Var4 = u97Var.d;
                            if (!w87Var4.i && w87Var4.d != null && w87Var4.e >= 0 && o97Var.d(ld2Var) && !i97Var.w()) {
                                w87 w87Var5 = u97Var.d;
                                i97Var.Z(ld2Var, w87Var5.e, w87Var5.f);
                                if (o97Var.c0) {
                                    o97Var.M = D(ld2Var, u97Var.d.e, false);
                                    o97Var.N = D(ld2Var, u97Var.d.f, true);
                                    o97Var.O = true;
                                    o97Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(od9 od9Var, int i) {
    }

    private final void F(od9 od9Var, int i) {
    }
}
