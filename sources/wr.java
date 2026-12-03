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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wr extends sc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(md2 md2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        s87 s87Var;
        if (md2Var != null) {
            td2 td2Var = md2Var.yb;
            u87 messageObject = md2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    md2Var.V2(true);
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
                                return ((jsb) arrayList2.get(size)).getY() + md2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (s87Var = md2Var.p3) == null) {
                        md2Var.V2(true);
                        int i2 = md2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = md2Var.v1 ? ep9.v(10.0f, md2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) md2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = s87Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            r87 r87Var = (r87) arrayList.get(i3);
                            StaticLayout staticLayout = r87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = r87Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (r87Var.r(arrayList, td2Var) + r87Var.f + r87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - r87Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + r87Var.r(arrayList, td2Var) + v + r87Var.f;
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
                return ((bs) obj).f3.size();
            case 1:
                return ((ic0) obj).f3.size() + 1;
            case 2:
                return ((k91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                w87 w87Var = ((q97) obj).r;
                if (w87Var == null) {
                    return 0;
                }
                return w87Var.f.size();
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

    @Override // sc9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], qub, stb] */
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
                as asVar = (as) pd9Var.a;
                e66 e66Var = (e66) ((bs) obj).f3.get(i);
                int i5 = as.h;
                zr zrVar = asVar.c;
                int i6 = e66Var.b;
                int i7 = e66Var.d;
                zrVar.setImageResource(i6);
                TextView textView = asVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!e66Var.e || ygc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(qf6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(qf6.M0(i7, null)));
                    no2 no2Var = new no2(R.drawable.msg_mini_premiumlock, 0);
                    no2Var.n = 1;
                    no2Var.c(pl.M(13.0f));
                    spannableString.setSpan(no2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = pl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                asVar.b(rye.a(e66Var), false);
                int M = pl.M(18.0f);
                int i8 = wtb.i6;
                uub.R(zrVar, wtb.i0(M, M, M, M, 0, wtb.w0(r12, i8, false), -16777216), r12, uub.M(i8), r12);
                zrVar.setForeground(e66Var.c);
                break;
            case 1:
                ic0 ic0Var = (ic0) obj;
                mc0 mc0Var = ic0Var.k3;
                ArrayList arrayList = ic0Var.f3;
                jc0 jc0Var = (jc0) pd9Var.a;
                if (pd9Var.f != 0) {
                    jc0Var.d = true;
                    i2 = ((e) mc0Var).currentAccount;
                    boolean z3 = !ygc.h(i2).p();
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
                        if (!ygc.h(i3).p()) {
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
                h91 h91Var = (h91) pd9Var.a;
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
                            u87 u87Var = ((i91) sparseArray2.get(keyAt)).a;
                            if (u87Var != null) {
                                boolean u2 = u87Var.u2();
                                if (u87.L4(u87Var.k)) {
                                    TLRPC.Document F0 = u87Var.F0();
                                    TLRPC.PhotoSize x = qe4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, es7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (u87Var.I1 != null) {
                                            imageReceiver.d0(er5.c(x2, F0), u2 ? "5_5_b" : "44_44", u87Var.I1, null, u87Var, 0);
                                        } else {
                                            imageReceiver.b0(er5.c(x2, F0), u2 ? "5_5_b" : "44_44", er5.c(x, F0), "b", null, u87Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = u87Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !u87Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = qe4.x(u87Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = qe4.x(u87Var.p0, es7.q5, false, x3, false);
                                        if (!u87Var.z0) {
                                            i4 = ((e) k91Var2).currentAccount;
                                            if (!ns3.q(i4).d(u87Var)) {
                                                BitmapDrawable bitmapDrawable2 = u87Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, u87Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, er5.f(x3, u87Var.n0), "b", null, u87Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = u87Var.I1;
                                        TLObject tLObject = u87Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            er5 f = er5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = u87Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, u87Var, u87.S5(u87Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(er5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", er5.f(x3, u87Var.n0), "b", null, x4 != null ? x4.size : 0L, null, u87Var, u87.S5(u87Var.k) ? 2 : 1);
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
                h91Var.a.l(qf6.e0(calendar.getTimeInMillis() / 1000, true), false);
                k91Var2.B0(h91Var, false);
                h91Var.c(k91Var.Q, k91Var.R);
                h91Var.b(1.0f);
                k91Var.B0(h91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                q97 q97Var = (q97) obj;
                su suVar = q97Var.f;
                int i16 = q97Var.a;
                w87 w87Var = q97Var.r;
                if (w87Var != null && pd9Var.f == 0) {
                    md2 md2Var = (md2) pd9Var.a;
                    md2Var.setInvalidateSpoilersParent(w87Var.i);
                    md2Var.B3(suVar.getMeasuredWidth(), suVar.getMeasuredHeight());
                    int f1 = md2Var.getMessageObject() != null ? md2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        q97Var.d0.d.b((u87) q97Var.r.f.get(i));
                    }
                    u87 u87Var2 = (u87) q97Var.r.f.get(i);
                    w87 w87Var2 = q97Var.r;
                    md2Var.z3(u87Var2, (p87) w87Var2.d.get(((u87) w87Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        md2Var.setDelegate(new hl2((byte) 22));
                    }
                    if (q97Var.r.f.size() > 1) {
                        md2Var.m3(i16 == 1, false);
                        boolean z5 = f1 == ((u87) q97Var.r.f.get(i)).f1();
                        w87 w87Var3 = q97Var.r;
                        boolean z6 = w87Var3.g.get(((u87) w87Var3.f.get(i)).f1(), false);
                        md2Var.o3(z6, z6, z5);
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
                asVar.addView(zrVar, sye.r(58, 58, 1));
                TextView textView = new TextView(context);
                asVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(wtb.w0(null, wtb.G6, false));
                asVar.addView(textView, sye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pl.M(0.5f)));
                paint2.setColor(-1);
                return new wb9(asVar);
            case 1:
                ic0 ic0Var = (ic0) obj;
                return new wb9(new jc0(ic0Var.k3, ic0Var.getContext()));
            case 2:
                return new wb9(new h91((k91) obj, viewGroup.getContext()));
            case 3:
                return new wb9(((q72) obj).M);
            case 4:
                return new wb9(new tb((byte) 7, ((l92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                q97 q97Var = (q97) obj;
                w97 w97Var = q97Var.d0;
                o97 o97Var = new o97(this, context2, w97Var.x, q97Var.K, w97Var.G);
                o97Var.setClipChildren(false);
                o97Var.setClipToPadding(false);
                o97Var.setDelegate(new p97(this));
                return new wb9(o97Var);
            default:
                oa6 oa6Var = new oa6(viewGroup.getContext(), null);
                oa6Var.setGravity(17);
                oa6Var.setTypeface(pl.o());
                oa6Var.setTextSize(1, 14.0f);
                oa6Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                oa6Var.setEllipsize(TextUtils.TruncateAt.END);
                oa6Var.setSingleLine();
                oa6Var.setMaxLines(1);
                oa6Var.setLayoutParams(new bd9(-2, pl.M(28.0f)));
                d5f.b(oa6Var, 0.075f, 1.4f);
                return new wb9(oa6Var);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                q97 q97Var = (q97) this.d;
                k97 k97Var = q97Var.e;
                w97 w97Var = q97Var.d0;
                if (q97Var.r != null && (i = q97Var.a) != 1) {
                    View view = pd9Var.a;
                    if (view instanceof md2) {
                        md2 md2Var = (md2) view;
                        if (i != 0) {
                            md2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            p87 c = q97Var.c(md2Var.getMessageObject());
                            md2Var.setDrawSelectionBackground(c == null);
                            md2Var.o3(true, c == null, false);
                            y87 y87Var = w97Var.d;
                            if (!y87Var.i && y87Var.d != null && q97Var.d(md2Var)) {
                                u87 messageObject = md2Var.getMessageObject();
                                y87 y87Var2 = w97Var.d;
                                rv1 rv1Var = y87Var2.d;
                                if (rv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = y87Var2.e) < 0 || y87Var2.f <= i2)) {
                                    String str = rv1Var.i;
                                    int[] f = str == null ? null : vq9.f(messageObject, str, rv1Var.o);
                                    y87 y87Var3 = w97Var.d;
                                    if (f != null) {
                                        y87Var3.e = f[0];
                                        y87Var3.f = f[1];
                                    } else {
                                        y87Var3.e = 0;
                                        y87Var3.f = Math.min(ah7.s1(w97Var.x).n4.X1.f(), rv1.d(messageObject));
                                    }
                                }
                            }
                            y87 y87Var4 = w97Var.d;
                            if (!y87Var4.i && y87Var4.d != null && y87Var4.e >= 0 && q97Var.d(md2Var) && !k97Var.w()) {
                                y87 y87Var5 = w97Var.d;
                                k97Var.Z(md2Var, y87Var5.e, y87Var5.f);
                                if (q97Var.c0) {
                                    q97Var.M = D(md2Var, w97Var.d.e, false);
                                    q97Var.N = D(md2Var, w97Var.d.f, true);
                                    q97Var.O = true;
                                    q97Var.c0 = false;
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
