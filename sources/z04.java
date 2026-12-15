// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z04 extends zf9 {
    public final /* synthetic */ j14 c;

    public z04(j14 j14Var) {
        this.c = j14Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 1;
    }

    public final int E(int i) {
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        int i2 = j14Var.y1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = v04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (v04Var.c.length > 1) {
                size = Math.min(j14Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // fg9
    public final int b() {
        int i;
        ArrayList arrayList;
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        ?? r1 = (wkc.h(j14Var.a).p() || (arrayList = v04Var.b) == null || arrayList.size() != 1 || !xa7.W3((TLRPC.TL_messages_stickerSet) v04Var.b.get(0))) ? 0 : 1;
        j14Var.y1 = r1;
        int i2 = r1 + 1;
        if (v04Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = v04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(v04Var.f.t1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, v04Var.c.length - 1) + i2 + i;
    }

    @Override // fg9
    public final int d(int i) {
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (j14Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = v04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (v04Var.c.length > 1) {
                size = Math.min(j14Var.t1.J << 1, size);
            }
            int i5 = size + 1 + i4;
            if (i3 == i5) {
                return 4;
            }
            i4 = i5 + 1;
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        s34 s34Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        j14 j14Var = this.c;
        yb5 yb5Var = j14Var.t1;
        v04 v04Var = j14Var.k1;
        int i2 = i - 1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (j14Var.y1) {
                i2 = i - 2;
            }
            c14 c14Var = (c14) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = v04Var.c;
                if (i4 >= arrayListArr.length) {
                    s34Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (v04Var.c.length > 1) {
                    size = Math.min(yb5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    s34Var = (s34) v04Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            bn bnVar = c14Var.c;
            if (bnVar != null || s34Var == null) {
                if (s34Var == null) {
                    if (bnVar == null) {
                        return;
                    }
                } else if (bnVar.documentId == s34Var.b) {
                    return;
                }
            }
            if (s34Var == null) {
                c14Var.c = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = s34Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < s34Var.a.documents.size(); i6++) {
                    document = s34Var.a.documents.get(i6);
                    if (document != null && document.id == s34Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                c14Var.c = new bn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                c14Var.c = new bn(s34Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                xyb.X(textView2, vxb.If, j14Var.H0);
                textView2.setText(bm.V2(fi6.M0(2131746649, null)));
                textView2.setPadding(bm.M(14.0f), 0, bm.M(30.0f), bm.M(14.0f));
                return;
            }
            return;
        }
        if (j14Var.y1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = v04Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (v04Var.c.length > 1) {
                size2 = Math.min(yb5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = v04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) v04Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!xa7.o3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < v04Var.c.length) {
            f14 f14Var = (f14) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = f14Var.d;
            TextView textView4 = f14Var.c;
            j14 j14Var2 = f14Var.y;
            ft8 ft8Var = f14Var.e;
            dd6 dd6Var = f14Var.a;
            f14Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                dd6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = j14.L1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            j14.L1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            zf4.g(e, r7);
                            if (charSequence == null) {
                            }
                            dd6Var.setText(charSequence);
                            textView = f14Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (ft8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            f14Var.a(z2, false);
                        }
                    }
                    Matcher matcher = pattern.matcher(tL_messages_stickerSet2.set.title);
                    while (true) {
                        ?? r6 = charSequence;
                        if (!matcher.find()) {
                            break;
                        }
                        if (charSequence == null) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messages_stickerSet2.set.title);
                            try {
                                dd6Var.setMovementMethod(new xl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                zf4.g(e, r7);
                                if (charSequence == null) {
                                }
                                dd6Var.setText(charSequence);
                                textView = f14Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = j14.L1;
                                    if (!wkc.h(j14Var2.a).p()) {
                                    }
                                }
                                if (ft8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                f14Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new e14(f14Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
                        b = 1;
                        charSequence = r6;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r7 = 1;
                    charSequence = charSequence;
                }
                if (charSequence == null) {
                    charSequence = tL_messages_stickerSet2.set.title;
                }
                dd6Var.setText(charSequence);
            }
            textView = f14Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(fi6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(fi6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && ft8Var != null) {
                Pattern pattern22 = j14.L1;
                if (!wkc.h(j14Var2.a).p()) {
                    ft8Var.setVisibility(0);
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            if (ft8Var != null) {
                ft8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = j14.L1;
                if (my6.d0(j14Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    f14Var.a(z2, false);
                }
            }
            z2 = false;
            f14Var.a(z2, false);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View i14Var;
        j14 j14Var = this.c;
        if (i == 0) {
            view = j14Var.j1;
        } else {
            if (i == 1) {
                c14 c14Var = new c14(j14Var.getContext());
                c14Var.a = new st5[2];
                view = c14Var;
            } else {
                if (i == 2) {
                    i14Var = new f14(j14Var, j14Var.getContext(), j14Var.k1.c.length <= 1);
                } else if (i == 3) {
                    i14Var = new TextView(j14Var.getContext());
                } else if (i == 4) {
                    i14Var = new i14(j14Var.getContext());
                    int i2 = vxb.wf;
                    Pattern pattern = j14.L1;
                    xyb.h(i2, j14Var.H0, i14Var);
                    ng9 ng9Var = new ng9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) ng9Var).topMargin = bm.M(14.0f);
                    i14Var.setLayoutParams(ng9Var);
                } else {
                    view = null;
                }
                view = i14Var;
            }
        }
        return new kf9(view);
    }
}
