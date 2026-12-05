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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wr extends yd9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(ld2 ld2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        c97 c97Var;
        if (ld2Var != null) {
            sd2 sd2Var = ld2Var.yb;
            e97 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ld2Var.V2(true);
                    vr9 vr9Var = messageObject.y2;
                    ArrayList arrayList2 = vr9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) vr9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((wtb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((wtb) arrayList2.get(size)).getY() + ld2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (c97Var = ld2Var.p3) == null) {
                        ld2Var.V2(true);
                        int i2 = ld2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = ld2Var.v1 ? io9.v(10.0f, ld2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) ld2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = c97Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            b97 b97Var = (b97) arrayList.get(i3);
                            StaticLayout staticLayout = b97Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = b97Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (b97Var.r(arrayList, sd2Var) + b97Var.f + b97Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - b97Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + b97Var.r(arrayList, sd2Var) + v + b97Var.f;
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

    @Override // yd9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((bs) obj).f3.size();
            case 1:
                return ((ic0) obj).f3.size() + 1;
            case 2:
                return ((k91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                g97 g97Var = ((aa7) obj).r;
                if (g97Var == null) {
                    return 0;
                }
                return g97Var.f.size();
            default:
                return ((oa8) obj).f.size();
        }
    }

    @Override // yd9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((ic0) obj).f3.size()) {
                    return 1L;
                }
                return ((hc0) r3.get(i)).a;
            case 2:
                k91 k91Var = (k91) obj;
                return ((k91Var.J - (i / 12)) * 100) + (k91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // yd9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((ic0) this.d).f3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], fwb, hvb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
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
                as asVar = (as) ue9Var.a;
                n66 n66Var = (n66) ((bs) obj).f3.get(i);
                int i5 = as.h;
                zr zrVar = asVar.c;
                int i6 = n66Var.b;
                int i7 = n66Var.d;
                zrVar.setImageResource(i6);
                TextView textView = asVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!n66Var.e || nic.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ag6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ag6.M0(i7, null)));
                    no2 no2Var = new no2(R.drawable.msg_mini_premiumlock, 0);
                    no2Var.n = 1;
                    no2Var.c(pl.M(13.0f));
                    spannableString.setSpan(no2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = pl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                asVar.b(i0f.a(n66Var), false);
                int M = pl.M(18.0f);
                int i8 = lvb.i6;
                jwb.R(zrVar, lvb.i0(M, M, M, M, 0, lvb.w0(r12, i8, false), -16777216), r12, jwb.M(i8), r12);
                zrVar.setForeground(n66Var.c);
                break;
            case 1:
                ic0 ic0Var = (ic0) obj;
                mc0 mc0Var = ic0Var.k3;
                ArrayList arrayList = ic0Var.f3;
                jc0 jc0Var = (jc0) ue9Var.a;
                if (ue9Var.f != 0) {
                    jc0Var.d = true;
                    i2 = ((e) mc0Var).currentAccount;
                    boolean z3 = !nic.h(i2).p();
                    if (jc0Var.w != z3) {
                        jc0Var.w = z3;
                        jc0Var.invalidate();
                    }
                    jc0Var.a = ic0Var.j3;
                    z = ic0Var.h3 == 1;
                    if (jc0Var.c != z) {
                        jc0Var.c = z;
                        jc0Var.invalidate();
                        break;
                    }
                } else {
                    jc0Var.d = false;
                    hc0 hc0Var = (hc0) arrayList.get(i);
                    if (hc0Var.b) {
                        i3 = ((e) mc0Var).currentAccount;
                        if (!nic.h(i3).p()) {
                            z2 = true;
                            if (jc0Var.w != z2) {
                                jc0Var.w = z2;
                                jc0Var.invalidate();
                            }
                            jc0Var.a = hc0Var;
                            z = ic0Var.h3 == ((hc0) arrayList.get(i)).a;
                            if (jc0Var.c == z) {
                                jc0Var.c = z;
                                jc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (jc0Var.w != z2) {
                    }
                    jc0Var.a = hc0Var;
                    if (ic0Var.h3 == ((hc0) arrayList.get(i)).a) {
                    }
                    if (jc0Var.c == z) {
                    }
                }
                break;
            case 2:
                h91 h91Var = (h91) ue9Var.a;
                k91 k91Var = (k91) obj;
                int i9 = k91Var.J - (i / 12);
                int i10 = k91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = h91Var.b;
                SparseArray sparseArray2 = (SparseArray) k91Var.T.get((i9 * 100) + i10);
                k91 k91Var2 = h91Var.y;
                boolean z4 = (i9 == h91Var.b && i10 == h91Var.c) ? false : true;
                h91Var.b = i9;
                h91Var.c = i10;
                h91Var.n = sparseArray2;
                if (z4 && h91Var.r != null) {
                    for (int i12 = 0; i12 < h91Var.r.size(); i12++) {
                        ((ImageReceiver) h91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) h91Var.r.valueAt(i12)).p0(null);
                    }
                    h91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (h91Var.r == null) {
                        h91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (h91Var.r.get(keyAt, r4) == null && ((i91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(h91Var);
                            e97 e97Var = ((i91) sparseArray2.get(keyAt)).a;
                            if (e97Var != null) {
                                boolean u2 = e97Var.u2();
                                if (e97.L4(e97Var.k)) {
                                    TLRPC.Document F0 = e97Var.F0();
                                    TLRPC.PhotoSize x = ze4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = ze4.x(F0.thumbs, rt7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (e97Var.I1 != null) {
                                            imageReceiver.d0(lr5.c(x2, F0), u2 ? "5_5_b" : "44_44", e97Var.I1, null, e97Var, 0);
                                        } else {
                                            imageReceiver.b0(lr5.c(x2, F0), u2 ? "5_5_b" : "44_44", lr5.c(x, F0), "b", null, e97Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = e97Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !e97Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = ze4.x(e97Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = ze4.x(e97Var.p0, rt7.q5, false, x3, false);
                                        if (!e97Var.z0) {
                                            i4 = ((e) k91Var2).currentAccount;
                                            if (!os3.q(i4).d(e97Var)) {
                                                BitmapDrawable bitmapDrawable2 = e97Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, e97Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, lr5.f(x3, e97Var.n0), "b", null, e97Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = e97Var.I1;
                                        TLObject tLObject = e97Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            lr5 f = lr5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = e97Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, e97Var, e97.S5(e97Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(lr5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", lr5.f(x3, e97Var.n0), "b", null, x4 != null ? x4.size : 0L, null, e97Var, e97.S5(e97Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(pl.M(22.0f));
                                h91Var.r.put(keyAt, imageReceiver);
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
                h91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                h91Var.e = (calendar.get(7) + 6) % 7;
                h91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = h91Var.d + h91Var.e;
                h91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                h91Var.a.l(ag6.e0(calendar.getTimeInMillis() / 1000, true), false);
                k91Var2.B0(h91Var, false);
                h91Var.c(k91Var.Q, k91Var.R);
                h91Var.b(1.0f);
                k91Var.B0(h91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                aa7 aa7Var = (aa7) obj;
                su suVar = aa7Var.f;
                int i16 = aa7Var.a;
                g97 g97Var = aa7Var.r;
                if (g97Var != null && ue9Var.f == 0) {
                    ld2 ld2Var = (ld2) ue9Var.a;
                    ld2Var.setInvalidateSpoilersParent(g97Var.i);
                    ld2Var.B3(suVar.getMeasuredWidth(), suVar.getMeasuredHeight());
                    int f1 = ld2Var.getMessageObject() != null ? ld2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        aa7Var.d0.d.b((e97) aa7Var.r.f.get(i));
                    }
                    e97 e97Var2 = (e97) aa7Var.r.f.get(i);
                    g97 g97Var2 = aa7Var.r;
                    ld2Var.z3(e97Var2, (z87) g97Var2.d.get(((e97) g97Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        ld2Var.setDelegate(new gl2((byte) 22));
                    }
                    if (aa7Var.r.f.size() > 1) {
                        ld2Var.m3(i16 == 1, false);
                        boolean z5 = f1 == ((e97) aa7Var.r.f.get(i)).f1();
                        g97 g97Var3 = aa7Var.r;
                        boolean z6 = g97Var3.g.get(((e97) g97Var3.f.get(i)).f1(), false);
                        ld2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) ue9Var.a;
                oa8 oa8Var = (oa8) obj;
                textView2.setText((CharSequence) oa8Var.f.get(i));
                textView2.setTextColor(i == oa8Var.d ? oa8Var.F : oa8Var.E);
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                as asVar = new as(context);
                Paint paint = new Paint(1);
                asVar.a = paint;
                Paint paint2 = new Paint(1);
                asVar.b = paint2;
                asVar.setOrientation(1);
                asVar.setWillNotDraw(false);
                zr zrVar = new zr(context);
                asVar.c = zrVar;
                zrVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                asVar.addView(zrVar, j0f.r(58, 58, 1));
                TextView textView = new TextView(context);
                asVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(lvb.w0(null, lvb.G6, false));
                asVar.addView(textView, j0f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pl.M(0.5f)));
                paint2.setColor(-1);
                return new dd9(asVar);
            case 1:
                ic0 ic0Var = (ic0) obj;
                return new dd9(new jc0(ic0Var.k3, ic0Var.getContext()));
            case 2:
                return new dd9(new h91((k91) obj, viewGroup.getContext()));
            case 3:
                return new dd9(((p72) obj).M);
            case 4:
                return new dd9(new tb((byte) 7, ((k92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                aa7 aa7Var = (aa7) obj;
                ga7 ga7Var = aa7Var.d0;
                y97 y97Var = new y97(this, context2, ga7Var.x, aa7Var.K, ga7Var.G);
                y97Var.setClipChildren(false);
                y97Var.setClipToPadding(false);
                y97Var.setDelegate(new z97(this));
                return new dd9(y97Var);
            default:
                ya6 ya6Var = new ya6(viewGroup.getContext(), null);
                ya6Var.setGravity(17);
                ya6Var.setTypeface(pl.o());
                ya6Var.setTextSize(1, 14.0f);
                ya6Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                ya6Var.setEllipsize(TextUtils.TruncateAt.END);
                ya6Var.setSingleLine();
                ya6Var.setMaxLines(1);
                ya6Var.setLayoutParams(new ge9(-2, pl.M(28.0f)));
                x6f.b(ya6Var, 0.075f, 1.4f);
                return new dd9(ya6Var);
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                aa7 aa7Var = (aa7) this.d;
                u97 u97Var = aa7Var.e;
                ga7 ga7Var = aa7Var.d0;
                if (aa7Var.r != null && (i = aa7Var.a) != 1) {
                    View view = ue9Var.a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        if (i != 0) {
                            ld2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            z87 c = aa7Var.c(ld2Var.getMessageObject());
                            ld2Var.setDrawSelectionBackground(c == null);
                            ld2Var.o3(true, c == null, false);
                            i97 i97Var = ga7Var.d;
                            if (!i97Var.i && i97Var.d != null && aa7Var.d(ld2Var)) {
                                e97 messageObject = ld2Var.getMessageObject();
                                i97 i97Var2 = ga7Var.d;
                                qv1 qv1Var = i97Var2.d;
                                if (qv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = i97Var2.e) < 0 || i97Var2.f <= i2)) {
                                    String str = qv1Var.i;
                                    int[] f = str == null ? null : zr9.f(messageObject, str, qv1Var.o);
                                    i97 i97Var3 = ga7Var.d;
                                    if (f != null) {
                                        i97Var3.e = f[0];
                                        i97Var3.f = f[1];
                                    } else {
                                        i97Var3.e = 0;
                                        i97Var3.f = Math.min(kh7.s1(ga7Var.x).n4.Y1.f(), qv1.d(messageObject));
                                    }
                                }
                            }
                            i97 i97Var4 = ga7Var.d;
                            if (!i97Var4.i && i97Var4.d != null && i97Var4.e >= 0 && aa7Var.d(ld2Var) && !u97Var.w()) {
                                i97 i97Var5 = ga7Var.d;
                                u97Var.Z(ld2Var, i97Var5.e, i97Var5.f);
                                if (aa7Var.c0) {
                                    aa7Var.M = D(ld2Var, ga7Var.d.e, false);
                                    aa7Var.N = D(ld2Var, ga7Var.d.f, true);
                                    aa7Var.O = true;
                                    aa7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(ue9 ue9Var, int i) {
    }

    private final void F(ue9 ue9Var, int i) {
    }
}
