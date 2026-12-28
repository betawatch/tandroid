// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zcb extends jf9 {
    public int H;
    public ImageView P;
    public TextView Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public String V;
    public final wie X;
    public final Context d;
    public final ck9 e;
    public final rrc[] f;
    public final LongSparseArray h;
    public final LongSparseArray n;
    public final int c = b6f.w0;
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseArray w = new SparseArray();
    public final SparseIntArray x = new SparseIntArray();
    public final SparseArray y = new SparseArray();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final HashMap K = new HashMap();
    public final HashMap L = new HashMap();
    public final HashMap M = new HashMap();
    public final ArrayList N = new ArrayList();
    public final SparseArray O = new SparseArray();
    public final ycb W = new ycb(this);

    public zcb(Context context, ck9 ck9Var, rrc[] rrcVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, wie wieVar) {
        this.d = context;
        this.e = ck9Var;
        this.f = rrcVarArr;
        this.h = longSparseArray;
        this.n = longSparseArray2;
        this.X = wieVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
    
        if (r0 != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(xc4 xc4Var, int i, boolean z) {
        boolean z2;
        xc4 xc4Var2;
        boolean z3;
        int i2 = this.c;
        sy6 e0 = sy6.e0(i2);
        ArrayList arrayList = e0.y0[0];
        rrc rrcVar = (rrc) this.s.get(i);
        boolean z4 = arrayList != null && arrayList.contains(Long.valueOf(rrcVar.set.id));
        int i3 = 0;
        while (true) {
            rrc[] rrcVarArr = this.f;
            if (i3 >= rrcVarArr.length) {
                z2 = false;
                break;
            }
            if (rrcVarArr[i3] != null) {
                TLRPC.TL_messages_stickerSet q0 = sy6.e0(i2).q0(rrcVarArr[i3].set.id);
                if (q0 != null && !q0.set.archived) {
                    rrcVarArr[i3] = null;
                } else if (rrcVarArr[i3].set.id == rrcVar.set.id) {
                    z2 = true;
                    break;
                }
            }
            i3++;
        }
        int C1 = TextUtils.isEmpty(this.V) ? -1 : nm.C1(rrcVar.set.title, this.V);
        if (C1 >= 0) {
            xc4Var2 = xc4Var;
            z3 = z;
            xc4Var2.c(rrcVar, z4, z3, C1, this.V.length(), z2);
        } else {
            xc4Var2 = xc4Var;
            z3 = z;
            xc4Var2.c(rrcVar, z4, z3, 0, 0, z2);
            if (!TextUtils.isEmpty(this.V) && nm.C1(rrcVar.set.short_name, this.V) == 0) {
                xc4Var2.d(this.V.length(), rrcVar.set.short_name);
            }
        }
        if (z4) {
            e0.h1(rrcVar.set.id);
        }
        long j = rrcVar.set.id;
        LongSparseArray longSparseArray = this.h;
        boolean z5 = longSparseArray.indexOfKey(j) >= 0;
        long j2 = rrcVar.set.id;
        LongSparseArray longSparseArray2 = this.n;
        boolean z6 = longSparseArray2.indexOfKey(j2) >= 0;
        if (z5) {
            if (xc4Var2.r) {
                longSparseArray.remove(rrcVar.set.id);
                z5 = false;
            }
            if (z6 && !xc4Var2.r) {
                longSparseArray2.remove(rrcVar.set.id);
            }
        }
        xc4Var2.b(!z2 && z5, z3);
        e0.s1(rrcVar);
        xc4Var2.setNeedDivider(i > 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1 >= r2.length) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r2[r1] != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r2[r1] = r8;
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r1 != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r9 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        r9.b(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r7.h.put(r8.set.id, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r9 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        ((d1f) r7.e.b).g(r9.getStickerSet(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        r9 = r7.O;
        r1 = r9.size();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r2 >= r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        r3 = (rrc) r9.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r3 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        if (r3.set.id != r8.set.id) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        h(r2, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0048, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(rrc rrcVar, xc4 xc4Var) {
        int i = 0;
        while (true) {
            rrc[] rrcVarArr = this.f;
            if (i >= rrcVarArr.length) {
                break;
            }
            if (rrcVarArr[i] != null) {
                TLRPC.TL_messages_stickerSet q0 = sy6.e0(this.c).q0(rrcVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    rrcVarArr[i] = null;
                    break;
                } else if (rrcVarArr[i].set.id == rrcVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    @Override // of9
    public final int b() {
        return Math.max(1, this.H + 1);
    }

    @Override // of9
    public final int d(int i) {
        if (i == 0 && this.H == 0) {
            return 5;
        }
        if (i == b() - 1) {
            return 4;
        }
        Object obj = this.s.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        return obj instanceof rrc ? 3 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v20, types: [org.telegram.tgnet.TLRPC$TL_messages_stickerSet, org.telegram.tgnet.TLRPC$messages_StickerSet] */
    @Override // of9
    public final void f() {
        ck9 ck9Var;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList<TLRPC.Document> arrayList3;
        ArrayList arrayList4;
        rrc rrcVar;
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseIntArray sparseIntArray = this.x;
        sparseIntArray.clear();
        SparseArray sparseArray3 = this.s;
        sparseArray3.clear();
        SparseArray sparseArray4 = this.O;
        sparseArray4.clear();
        SparseArray sparseArray5 = this.y;
        sparseArray5.clear();
        this.H = 0;
        ArrayList arrayList5 = this.I;
        int size = arrayList5.size();
        ArrayList arrayList6 = this.J;
        int size2 = arrayList6.size();
        ArrayList arrayList7 = this.N;
        int i3 = !arrayList7.isEmpty() ? 1 : 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size + size2 + i3) {
            SparseArray sparseArray6 = this.w;
            ck9 ck9Var2 = this.e;
            if (i4 < size2) {
                ck9Var = ck9Var2;
                ?? r6 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i4);
                i = size;
                arrayList3 = r6.documents;
                sparseArray = sparseArray5;
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                i2 = i3;
                rrcVar = r6;
            } else {
                ck9Var = ck9Var2;
                i = size;
                int i6 = i4 - size2;
                if (i6 < i3) {
                    int size3 = arrayList7.size();
                    String str = "";
                    arrayList = arrayList6;
                    i2 = i3;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < size3) {
                        int i9 = size3;
                        ArrayList arrayList8 = (ArrayList) arrayList7.get(i7);
                        int i10 = i7;
                        String str2 = (String) this.M.get(arrayList8);
                        if (str2 != null && !str.equals(str2)) {
                            sparseArray5.put(this.H + i8, str2);
                            str = str2;
                        }
                        int size4 = arrayList8.size();
                        SparseArray sparseArray7 = sparseArray5;
                        int i11 = 0;
                        while (i11 < size4) {
                            String str3 = str;
                            int i12 = this.H + i8;
                            int i13 = size4;
                            int g = (i8 / ck9Var.g()) + i5;
                            int i14 = i11;
                            TLRPC.Document document = (TLRPC.Document) arrayList8.get(i11);
                            sparseArray3.put(i12, document);
                            ArrayList arrayList9 = arrayList7;
                            int i15 = i8;
                            TLRPC.TL_messages_stickerSet q0 = sy6.e0(this.c).q0(sy6.s0(document));
                            if (q0 != null) {
                                sparseArray6.put(i12, q0);
                            }
                            sparseIntArray.put(i12, g);
                            i8 = i15 + 1;
                            i11 = i14 + 1;
                            str = str3;
                            size4 = i13;
                            arrayList7 = arrayList9;
                        }
                        i7 = i10 + 1;
                        size3 = i9;
                        sparseArray5 = sparseArray7;
                    }
                    sparseArray = sparseArray5;
                    arrayList2 = arrayList7;
                    int ceil = (int) Math.ceil(i8 / ck9Var.g());
                    for (int i16 = 0; i16 < ceil; i16++) {
                        sparseArray2.put(i5 + i16, Integer.valueOf(i8));
                    }
                    this.H = (ck9Var.g() * ceil) + this.H;
                    i5 += ceil;
                    arrayList4 = arrayList5;
                    i4++;
                    size = i;
                    arrayList6 = arrayList;
                    i3 = i2;
                    sparseArray5 = sparseArray;
                    arrayList5 = arrayList4;
                    arrayList7 = arrayList2;
                } else {
                    sparseArray = sparseArray5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList7;
                    i2 = i3;
                    rrc rrcVar2 = (rrc) arrayList5.get(i6 - i2);
                    arrayList3 = rrcVar2.covers;
                    rrcVar = rrcVar2;
                }
            }
            if (!arrayList3.isEmpty()) {
                int ceil2 = (int) Math.ceil(arrayList3.size() / ck9Var.g());
                sparseArray3.put(this.H, rrcVar);
                if (i4 >= size2 && (rrcVar instanceof rrc)) {
                    sparseArray4.put(this.H, rrcVar);
                }
                sparseIntArray.put(this.H, i5);
                int size5 = arrayList3.size();
                int i17 = 0;
                while (i17 < size5) {
                    int i18 = i17 + 1;
                    int i19 = ceil2;
                    int i20 = this.H + i18;
                    int g2 = i17 / ck9Var.g();
                    ArrayList arrayList10 = arrayList5;
                    sparseArray3.put(i20, arrayList3.get(i17));
                    sparseArray6.put(i20, rrcVar);
                    sparseIntArray.put(i20, g2 + i5 + 1);
                    if (i4 >= size2 && (rrcVar instanceof rrc)) {
                        sparseArray4.put(i20, rrcVar);
                    }
                    i17 = i18;
                    ceil2 = i19;
                    arrayList5 = arrayList10;
                }
                int i21 = ceil2;
                arrayList4 = arrayList5;
                int i22 = i21 + 1;
                for (int i23 = 0; i23 < i22; i23++) {
                    sparseArray2.put(i5 + i23, rrcVar);
                }
                this.H = (ck9Var.g() * i21) + 1 + this.H;
                i5 += i22;
                i4++;
                size = i;
                arrayList6 = arrayList;
                i3 = i2;
                sparseArray5 = sparseArray;
                arrayList5 = arrayList4;
                arrayList7 = arrayList2;
            }
            arrayList4 = arrayList5;
            i4++;
            size = i;
            arrayList6 = arrayList;
            i3 = i2;
            sparseArray5 = sparseArray;
            arrayList5 = arrayList4;
            arrayList7 = arrayList2;
        }
        super.f();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        SparseArray sparseArray = this.s;
        if (i2 == 0) {
            ((xab) view).d((TLRPC.Document) sparseArray.get(i), null, this.w.get(i), (String) this.y.get(i), false, false);
            return;
        }
        if (i2 == 1) {
            ((y54) view).setHeight(0);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                E((xc4) view, i, false);
                return;
            }
            return;
        }
        vbb vbbVar = (vbb) view;
        Object obj = sparseArray.get(i);
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!TextUtils.isEmpty(this.V) && this.K.containsKey(tL_messages_stickerSet)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet != null) {
                    vbbVar.a(0, stickerSet.title);
                }
                vbbVar.c(this.V.length(), tL_messages_stickerSet.set.short_name);
                return;
            }
            Integer num = (Integer) this.L.get(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            if (stickerSet2 != null && num != null) {
                vbbVar.b(stickerSet2.title, 0, null, num.intValue(), !TextUtils.isEmpty(this.V) ? this.V.length() : 0);
            }
            vbbVar.c(0, null);
        }
    }

    @Override // of9
    public final void w(kg9 kg9Var, int i, List list) {
        if (list.contains(0) && kg9Var.f == 3) {
            E((xc4) kg9Var.a, i, true);
        } else {
            t(kg9Var, i);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 2;
        wie wieVar = this.X;
        Context context = this.d;
        if (i == 0) {
            k54 k54Var = new k54(context, false, wieVar, b);
            k54Var.getImageView().k0(3);
            view = k54Var;
        } else if (i == 1) {
            view = new y54(context);
        } else if (i == 2) {
            view = new vbb(this.d, false, true, this.X, false);
        } else if (i == 3) {
            xc4 xc4Var = new xc4(17, this.X, this.d, true, true);
            xc4Var.setAddOnClickListener(new dja(this, (byte) 19));
            view = xc4Var;
        } else if (i != 4) {
            view = null;
            if (i == 5) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                ImageView imageView = new ImageView(context);
                this.P = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.P.setImageResource(R.drawable.stickers_empty);
                ImageView imageView2 = this.P;
                int i2 = aje.xf;
                cke.s(imageView2, i2, wieVar, PorterDuff.Mode.MULTIPLY);
                linearLayout.addView(this.P, nqh.o(-2, -2));
                linearLayout.addView(new Space(context), nqh.o(-1, 15));
                TextView textView = new TextView(context);
                this.Q = textView;
                textView.setText(ki6.M0(2131747718, null));
                this.Q.setTextSize(1, 16.0f);
                cke.X(this.Q, i2, wieVar);
                linearLayout.addView(this.Q, nqh.o(-2, -2));
                linearLayout.setMinimumHeight(nm.M(112.0f));
                linearLayout.setLayoutParams(nqh.c(-1.0f, -1));
                view = linearLayout;
            }
        } else {
            view = new View(context);
        }
        return new ue9(view);
    }
}
