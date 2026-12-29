// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x4f extends bh9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final /* synthetic */ y4f y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public x4f(y4f y4fVar, Context context) {
        this.y = y4fVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r8.get(r0).equals(-1) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i, View view, boolean z) {
        juc jucVar;
        boolean z2;
        boolean z3;
        y4f y4fVar = this.y;
        LongSparseArray longSparseArray = y4fVar.e;
        LongSparseArray longSparseArray2 = y4fVar.d;
        juc[] jucVarArr = y4fVar.c;
        int i2 = y4fVar.a;
        zz6 e0 = zz6.e0(i2);
        int i3 = this.x;
        SparseArray sparseArray = this.d;
        boolean z4 = true;
        ArrayList arrayList = this.e;
        if (i < i3) {
            jucVar = (juc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            ArrayList arrayList2 = e0.y0[0];
            boolean z5 = arrayList2 != null && arrayList2.contains(Long.valueOf(jucVar.set.id));
            if (z5) {
                e0.h1(jucVar.set.id);
            }
            z2 = z5;
        } else {
            jucVar = (juc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            z2 = false;
        }
        juc jucVar2 = jucVar;
        e0.s1(jucVar2);
        int i4 = 0;
        while (true) {
            if (i4 >= jucVarArr.length) {
                z3 = false;
                break;
            }
            if (jucVarArr[i4] != null) {
                TLRPC.TL_messages_stickerSet q0 = zz6.e0(i2).q0(jucVarArr[i4].set.id);
                if (q0 != null && !q0.set.archived) {
                    jucVarArr[i4] = null;
                } else if (jucVarArr[i4].set.id == jucVar2.set.id) {
                    z3 = true;
                    break;
                }
            }
            i4++;
        }
        boolean E0 = e0.E0(jucVar2.set.id, true);
        boolean z6 = longSparseArray2.indexOfKey(jucVar2.set.id) >= 0;
        boolean z7 = longSparseArray.indexOfKey(jucVar2.set.id) >= 0;
        if (z6 && E0) {
            longSparseArray2.remove(jucVar2.set.id);
            z6 = false;
        } else if (z7 && !E0) {
            longSparseArray.remove(jucVar2.set.id);
        }
        yc4 yc4Var = (yc4) view;
        yc4Var.c(jucVar2, z2, z, 0, 0, z3);
        yc4Var.b(!z3 && z6, z);
        if (i > 0) {
            int i5 = i - 1;
            if (sparseArray.get(i5) != null) {
            }
            yc4Var.setNeedDivider(z4);
        }
        z4 = false;
        yc4Var.setNeedDivider(z4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r3 >= r1.length) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r1[r3] != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r1[r3] = r9;
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r1 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r10 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if ((r10 instanceof vc4) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        ((vc4) r10).f.a(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r10 instanceof yc4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        ((yc4) r10).b(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r0.d.put(r9.set.id, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r10 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        r0.b.g(r9, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        r10 = r8.f;
        r0 = r10.size();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r1 >= r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        r3 = (juc) r10.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r3 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (r3.set.id != r9.set.id) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        h(r1, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x004a, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(juc jucVar, FrameLayout frameLayout) {
        y4f y4fVar = this.y;
        juc[] jucVarArr = y4fVar.c;
        int i = 0;
        while (true) {
            if (i >= jucVarArr.length) {
                break;
            }
            if (jucVarArr[i] != null) {
                TLRPC.TL_messages_stickerSet q0 = zz6.e0(y4fVar.a).q0(jucVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    jucVarArr[i] = null;
                    break;
                } else if (jucVarArr[i].set.id == jucVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    public final void G() {
        int i;
        int i2;
        y4f y4fVar = this.y;
        int measuredWidth = y4fVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / nm.M(72.0f));
            this.w = max;
            r4f r4fVar = y4fVar.r;
            if (r4fVar.J != max) {
                r4fVar.x1(max);
                y4fVar.N = false;
            }
        }
        if (y4fVar.N) {
            return;
        }
        SparseArray sparseArray = this.d;
        sparseArray.clear();
        SparseArray sparseArray2 = this.f;
        sparseArray2.clear();
        HashMap hashMap = this.h;
        hashMap.clear();
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.x = 0;
        zz6 e0 = zz6.e0(y4fVar.a);
        ArrayList arrayList2 = new ArrayList(e0.w0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            juc jucVar = (juc) arrayList2.get(i4);
            if (!jucVar.covers.isEmpty() || jucVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(jucVar);
                sparseArray2.put(this.x, jucVar);
                hashMap.put(jucVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (jucVar.covers.isEmpty()) {
                    sparseArray.put(this.x, jucVar.cover);
                } else {
                    i6 = (int) Math.ceil(jucVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < jucVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, jucVar.covers.get(i10));
                    }
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, jucVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            y4fVar.N = true;
            y4fVar.O = e0.a0();
        }
        f();
    }

    @Override // gh9
    public final int b() {
        return this.x + 1;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        return obj.equals(-1) ? 4 : 2;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            ((qcb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
        } else {
            if (i2 == 1) {
                ((z54) view).setHeight(nm.M(82.0f));
                return;
            }
            if (i2 != 2) {
                if (i2 == 4) {
                    ((kd5) view).setText(fj6.M0(2131747296, null));
                    return;
                } else if (i2 != 5) {
                    return;
                }
            }
            E(i, view, false);
        }
    }

    @Override // gh9
    public final void w(ci9 ci9Var, int i, List list) {
        if (!list.contains(0)) {
            t(ci9Var, i);
            return;
        }
        int i2 = ci9Var.f;
        if (i2 == 2 || i2 == 5) {
            E(i, ci9Var.a, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        y4f y4fVar = this.y;
        ule uleVar = y4fVar.T;
        final byte b = 0;
        boolean z = false;
        byte b2 = 3;
        Context context = this.c;
        if (i != 0) {
            final byte b3 = 1;
            if (i == 1) {
                frameLayout = new z54(context);
            } else if (i == 2) {
                yc4 yc4Var = new yc4(17, y4fVar.T, this.c, true, true);
                yc4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: w4f
                    public final /* synthetic */ x4f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        x4f x4fVar = this.b;
                        switch (b4) {
                            case 0:
                                yc4 yc4Var2 = (yc4) view.getParent();
                                juc stickerSet = yc4Var2.getStickerSet();
                                y4f y4fVar2 = x4fVar.y;
                                LongSparseArray longSparseArray = y4fVar2.d;
                                LongSparseArray longSparseArray2 = y4fVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!yc4Var2.r) {
                                        x4fVar.F(stickerSet, yc4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        y4fVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vc4 vc4Var = (vc4) view.getParent();
                                juc stickerSet2 = vc4Var.getStickerSet();
                                y4f y4fVar3 = x4fVar.y;
                                LongSparseArray longSparseArray3 = y4fVar3.d;
                                LongSparseArray longSparseArray4 = y4fVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!vc4Var.w) {
                                        x4fVar.F(stickerSet2, vc4Var);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        y4fVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                frameLayout = yc4Var;
            } else if (i == 3) {
                frameLayout = new View(context);
            } else if (i == 4) {
                frameLayout = new kd5(context, uleVar);
            } else if (i != 5) {
                frameLayout = null;
            } else {
                vc4 vc4Var = new vc4(context, uleVar);
                vc4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: w4f
                    public final /* synthetic */ x4f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        x4f x4fVar = this.b;
                        switch (b4) {
                            case 0:
                                yc4 yc4Var2 = (yc4) view.getParent();
                                juc stickerSet = yc4Var2.getStickerSet();
                                y4f y4fVar2 = x4fVar.y;
                                LongSparseArray longSparseArray = y4fVar2.d;
                                LongSparseArray longSparseArray2 = y4fVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!yc4Var2.r) {
                                        x4fVar.F(stickerSet, yc4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        y4fVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vc4 vc4Var2 = (vc4) view.getParent();
                                juc stickerSet2 = vc4Var2.getStickerSet();
                                y4f y4fVar3 = x4fVar.y;
                                LongSparseArray longSparseArray3 = y4fVar3.d;
                                LongSparseArray longSparseArray4 = y4fVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!vc4Var2.w) {
                                        x4fVar.F(stickerSet2, vc4Var2);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        y4fVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                vc4Var.getImageView().setLayerNum(3);
                frameLayout = vc4Var;
            }
        } else {
            l54 l54Var = new l54(context, z ? 1 : 0, uleVar, b2);
            l54Var.getImageView().k0(3);
            frameLayout = l54Var;
        }
        return new mg9(frameLayout);
    }
}
