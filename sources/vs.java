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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vs extends of9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(od2 od2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        ua7 ua7Var;
        if (od2Var != null) {
            vd2 vd2Var = od2Var.Hb;
            xa7 messageObject = od2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    od2Var.h3(true);
                    ft9 ft9Var = messageObject.z2;
                    ArrayList arrayList2 = ft9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) ft9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((mhe) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((mhe) arrayList2.get(size)).getY() + od2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (ua7Var = od2Var.s3) == null) {
                        od2Var.h3(true);
                        int i2 = od2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = od2Var.y1 ? g59.v(10.0f, od2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) od2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = ua7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ta7 ta7Var = (ta7) arrayList.get(i3);
                            StaticLayout staticLayout = ta7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ta7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (ta7Var.r(arrayList, vd2Var) + ta7Var.f + ta7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ta7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ta7Var.r(arrayList, vd2Var) + v + ta7Var.f;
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

    @Override // of9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((at) obj).i3.size();
            case 1:
                return ((md0) obj).i3.size() + 1;
            case 2:
                return ((da1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                za7 za7Var = ((qb7) obj).r;
                if (za7Var == null) {
                    return 0;
                }
                return za7Var.f.size();
            default:
                return ((tc8) obj).f.size();
        }
    }

    @Override // of9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((md0) obj).i3.size()) {
                    return 1L;
                }
                return ((ld0) r3.get(i)).a;
            case 2:
                da1 da1Var = (da1) obj;
                return ((da1Var.M - (i / 12)) * 100) + (da1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // of9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((md0) this.d).i3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0374  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], wie, yje] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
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
                zs zsVar = (zs) kg9Var.a;
                b96 b96Var = (b96) ((at) obj).i3.get(i);
                int i5 = zs.h;
                ys ysVar = zsVar.c;
                int i6 = b96Var.b;
                int i7 = b96Var.d;
                ysVar.setImageResource(i6);
                TextView textView = zsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!b96Var.e || b6f.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ki6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ki6.M0(i7, null)));
                    so2 so2Var = new so2(R.drawable.msg_mini_premiumlock, 0);
                    so2Var.n = 1;
                    so2Var.c(nm.M(13.0f));
                    spannableString.setSpan(so2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = nm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                zsVar.b(kqh.a(b96Var), false);
                int M = nm.M(18.0f);
                int i8 = aje.c6;
                cke.R(ysVar, aje.h0(M, M, M, M, 0, aje.v0(r12, i8, false), -16777216), r12, cke.M(i8), r12);
                ysVar.setForeground(b96Var.c);
                break;
            case 1:
                md0 md0Var = (md0) obj;
                qd0 qd0Var = md0Var.n3;
                ArrayList arrayList = md0Var.i3;
                nd0 nd0Var = (nd0) kg9Var.a;
                if (kg9Var.f != 0) {
                    nd0Var.d = true;
                    i2 = ((e) qd0Var).currentAccount;
                    boolean z3 = !b6f.h(i2).p();
                    if (nd0Var.w != z3) {
                        nd0Var.w = z3;
                        nd0Var.invalidate();
                    }
                    nd0Var.a = md0Var.m3;
                    z = md0Var.k3 == 1;
                    if (nd0Var.c != z) {
                        nd0Var.c = z;
                        nd0Var.invalidate();
                        break;
                    }
                } else {
                    nd0Var.d = false;
                    ld0 ld0Var = (ld0) arrayList.get(i);
                    if (ld0Var.b) {
                        i3 = ((e) qd0Var).currentAccount;
                        if (!b6f.h(i3).p()) {
                            z2 = true;
                            if (nd0Var.w != z2) {
                                nd0Var.w = z2;
                                nd0Var.invalidate();
                            }
                            nd0Var.a = ld0Var;
                            z = md0Var.k3 == ((ld0) arrayList.get(i)).a;
                            if (nd0Var.c == z) {
                                nd0Var.c = z;
                                nd0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (nd0Var.w != z2) {
                    }
                    nd0Var.a = ld0Var;
                    if (md0Var.k3 == ((ld0) arrayList.get(i)).a) {
                    }
                    if (nd0Var.c == z) {
                    }
                }
                break;
            case 2:
                aa1 aa1Var = (aa1) kg9Var.a;
                da1 da1Var = (da1) obj;
                int i9 = da1Var.M - (i / 12);
                int i10 = da1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = aa1Var.b;
                SparseArray sparseArray2 = (SparseArray) da1Var.W.get((i9 * 100) + i10);
                da1 da1Var2 = aa1Var.y;
                boolean z4 = (i9 == aa1Var.b && i10 == aa1Var.c) ? false : true;
                aa1Var.b = i9;
                aa1Var.c = i10;
                aa1Var.n = sparseArray2;
                if (z4 && aa1Var.r != null) {
                    for (int i12 = 0; i12 < aa1Var.r.size(); i12++) {
                        ((ImageReceiver) aa1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) aa1Var.r.valueAt(i12)).n0(null);
                    }
                    aa1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (aa1Var.r == null) {
                        aa1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (aa1Var.r.get(keyAt, r4) == null && ((ba1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.n0(aa1Var);
                            xa7 xa7Var = ((ba1) sparseArray2.get(keyAt)).a;
                            if (xa7Var != null) {
                                boolean D2 = xa7Var.D2();
                                if (xa7.Y4(xa7Var.k)) {
                                    TLRPC.Document I0 = xa7Var.I0();
                                    TLRPC.PhotoSize y = og4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = og4.y(I0.thumbs, yv7.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (xa7Var.I1 != null) {
                                            imageReceiver.b0(yt5.c(y2, I0), D2 ? "5_5_b" : "44_44", xa7Var.I1, null, xa7Var, 0);
                                        } else {
                                            imageReceiver.Z(yt5.c(y2, I0), D2 ? "5_5_b" : "44_44", yt5.c(y, I0), "b", null, xa7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !xa7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = og4.y(xa7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = og4.y(xa7Var.p0, yv7.q5, false, y3, false);
                                        if (!xa7Var.z0) {
                                            i4 = ((e) da1Var2).currentAccount;
                                            if (!au3.q(i4).d(xa7Var)) {
                                                BitmapDrawable bitmapDrawable2 = xa7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.b0(null, null, bitmapDrawable2, null, xa7Var, 0);
                                                } else {
                                                    imageReceiver.Z(null, null, yt5.f(y3, xa7Var.n0), "b", null, xa7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = xa7Var.I1;
                                        TLObject tLObject = xa7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            yt5 f = yt5.f(y4, tLObject);
                                            String str = D2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = xa7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.X(f, str, null, null, bitmapDrawable, r19, null, xa7Var, xa7.g6(xa7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.X(yt5.f(y4, tLObject), D2 ? "5_5_b" : "44_44", yt5.f(y3, xa7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, xa7Var, xa7.g6(xa7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.o0(nm.M(22.0f));
                                aa1Var.r.put(keyAt, imageReceiver);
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
                aa1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                aa1Var.e = (calendar.get(7) + 6) % 7;
                aa1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = aa1Var.d + aa1Var.e;
                aa1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                aa1Var.a.l(ki6.e0(calendar.getTimeInMillis() / 1000, true), false);
                da1Var2.J0(aa1Var, false);
                aa1Var.c(da1Var.T, da1Var.U);
                aa1Var.b(1.0f);
                da1Var.J0(aa1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                qb7 qb7Var = (qb7) obj;
                ov ovVar = qb7Var.f;
                int i16 = qb7Var.a;
                za7 za7Var = qb7Var.r;
                if (za7Var != null && kg9Var.f == 0) {
                    od2 od2Var = (od2) kg9Var.a;
                    od2Var.setInvalidateSpoilersParent(za7Var.i);
                    od2Var.P3(ovVar.getMeasuredWidth(), ovVar.getMeasuredHeight());
                    int j1 = od2Var.getMessageObject() != null ? od2Var.getMessageObject().j1() : 0;
                    if (i16 == 2) {
                        qb7Var.g0.d.b((xa7) qb7Var.r.f.get(i));
                    }
                    xa7 xa7Var2 = (xa7) qb7Var.r.f.get(i);
                    za7 za7Var2 = qb7Var.r;
                    od2Var.M3(xa7Var2, (ra7) za7Var2.d.get(((xa7) za7Var2.f.get(i)).h1()), true, true, false);
                    if (i16 == 1) {
                        od2Var.setDelegate(new gn7());
                    }
                    if (qb7Var.r.f.size() > 1) {
                        od2Var.z3(i16 == 1, false);
                        boolean z5 = j1 == ((xa7) qb7Var.r.f.get(i)).j1();
                        za7 za7Var3 = qb7Var.r;
                        boolean z6 = za7Var3.g.get(((xa7) za7Var3.f.get(i)).j1(), false);
                        od2Var.B3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) kg9Var.a;
                tc8 tc8Var = (tc8) obj;
                textView2.setText((CharSequence) tc8Var.f.get(i));
                textView2.setTextColor(i == tc8Var.d ? tc8Var.I : tc8Var.H);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                zs zsVar = new zs(context);
                Paint paint = new Paint(1);
                zsVar.a = paint;
                Paint paint2 = new Paint(1);
                zsVar.b = paint2;
                zsVar.setOrientation(1);
                zsVar.setWillNotDraw(false);
                ys ysVar = new ys(context);
                zsVar.c = ysVar;
                ysVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                zsVar.addView(ysVar, nqh.r(58, 58, 1));
                TextView textView = new TextView(context);
                zsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(aje.v0(null, aje.A6, false));
                zsVar.addView(textView, nqh.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, nm.M(0.5f)));
                paint2.setColor(-1);
                return new ue9(zsVar);
            case 1:
                md0 md0Var = (md0) obj;
                return new ue9(new nd0(md0Var.n3, md0Var.getContext()));
            case 2:
                return new ue9(new aa1((da1) obj, viewGroup.getContext()));
            case 3:
                return new ue9(((o72) obj).P);
            case 4:
                return new ue9(new ub((byte) 7, ((i92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                qb7 qb7Var = (qb7) obj;
                wb7 wb7Var = qb7Var.g0;
                pb7 pb7Var = new pb7(this, context2, wb7Var.x, qb7Var.N, wb7Var.J);
                pb7Var.setClipChildren(false);
                pb7Var.setClipToPadding(false);
                pb7Var.setDelegate(new mk4(this));
                return new ue9(pb7Var);
            default:
                kd6 kd6Var = new kd6(viewGroup.getContext(), null);
                kd6Var.setGravity(17);
                kd6Var.setTypeface(nm.o());
                kd6Var.setTextSize(1, 14.0f);
                kd6Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                kd6Var.setEllipsize(TextUtils.TruncateAt.END);
                kd6Var.setSingleLine();
                kd6Var.setMaxLines(1);
                kd6Var.setLayoutParams(new wf9(-2, nm.M(28.0f)));
                cxh.b(kd6Var, 0.075f, 1.4f);
                return new ue9(kd6Var);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                qb7 qb7Var = (qb7) this.d;
                lb7 lb7Var = qb7Var.e;
                wb7 wb7Var = qb7Var.g0;
                if (qb7Var.r != null && (i = qb7Var.a) != 1) {
                    View view = kg9Var.a;
                    if (view instanceof od2) {
                        od2 od2Var = (od2) view;
                        if (i != 0) {
                            od2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ra7 c = qb7Var.c(od2Var.getMessageObject());
                            od2Var.setDrawSelectionBackground(c == null);
                            od2Var.B3(true, c == null, false);
                            bb7 bb7Var = wb7Var.d;
                            if (!bb7Var.i && bb7Var.d != null && qb7Var.d(od2Var)) {
                                xa7 messageObject = od2Var.getMessageObject();
                                bb7 bb7Var2 = wb7Var.d;
                                pv1 pv1Var = bb7Var2.d;
                                if (pv1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = bb7Var2.e) < 0 || bb7Var2.f <= i2)) {
                                    String str = pv1Var.i;
                                    int[] f = str == null ? null : jt9.f(messageObject, str, pv1Var.o);
                                    bb7 bb7Var3 = wb7Var.d;
                                    if (f != null) {
                                        bb7Var3.e = f[0];
                                        bb7Var3.f = f[1];
                                    } else {
                                        bb7Var3.e = 0;
                                        bb7Var3.f = Math.min(gj7.w1(wb7Var.x).r4.d2.f(), pv1.d(messageObject));
                                    }
                                }
                            }
                            bb7 bb7Var4 = wb7Var.d;
                            if (!bb7Var4.i && bb7Var4.d != null && bb7Var4.e >= 0 && qb7Var.d(od2Var) && !lb7Var.w()) {
                                bb7 bb7Var5 = wb7Var.d;
                                lb7Var.Z(od2Var, bb7Var5.e, bb7Var5.f);
                                if (qb7Var.f0) {
                                    qb7Var.P = D(od2Var, wb7Var.d.e, false);
                                    qb7Var.Q = D(od2Var, wb7Var.d.f, true);
                                    qb7Var.R = true;
                                    qb7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(kg9 kg9Var, int i) {
    }

    private final void F(kg9 kg9Var, int i) {
    }
}
