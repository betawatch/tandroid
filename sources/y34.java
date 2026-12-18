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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y34 extends an9 {
    public final /* synthetic */ h44 c;

    public y34(h44 h44Var) {
        this.c = h44Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 1;
    }

    public final int E(int i) {
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        int i2 = h44Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = u34Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (u34Var.c.length > 1) {
                size = Math.min(h44Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // gn9
    public final int b() {
        int i;
        ArrayList arrayList;
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        ?? r1 = (ztc.h(h44Var.a).p() || (arrayList = u34Var.b) == null || arrayList.size() != 1 || !ug7.Z3((TLRPC.TL_messages_stickerSet) u34Var.b.get(0))) ? 0 : 1;
        h44Var.B1 = r1;
        int i2 = r1 + 1;
        if (u34Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = u34Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(u34Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, u34Var.c.length - 1) + i2 + i;
    }

    @Override // gn9
    public final int d(int i) {
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (h44Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = u34Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (u34Var.c.length > 1) {
                size = Math.min(h44Var.w1.J << 1, size);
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        p64 p64Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        h44 h44Var = this.c;
        tg5 tg5Var = h44Var.w1;
        u34 u34Var = h44Var.n1;
        int i2 = i - 1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (h44Var.B1) {
                i2 = i - 2;
            }
            a44 a44Var = (a44) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = u34Var.c;
                if (i4 >= arrayListArr.length) {
                    p64Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (u34Var.c.length > 1) {
                    size = Math.min(tg5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    p64Var = (p64) u34Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            cn cnVar = a44Var.a;
            if (cnVar != null || p64Var == null) {
                if (p64Var == null) {
                    if (cnVar == null) {
                        return;
                    }
                } else if (cnVar.documentId == p64Var.b) {
                    return;
                }
            }
            if (p64Var == null) {
                a44Var.a = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p64Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < p64Var.a.documents.size(); i6++) {
                    document = p64Var.a.documents.get(i6);
                    if (document != null && document.id == p64Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                a44Var.a = new cn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                a44Var.a = new cn(p64Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                m7c.X(textView2, j6c.If, h44Var.K0);
                textView2.setText(cm.V2(on6.M0(2131746613, null)));
                textView2.setPadding(cm.M(14.0f), 0, cm.M(30.0f), cm.M(14.0f));
                return;
            }
            return;
        }
        if (h44Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = u34Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (u34Var.c.length > 1) {
                size2 = Math.min(tg5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = u34Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) u34Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!ug7.r3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < u34Var.c.length) {
            d44 d44Var = (d44) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = d44Var.d;
            TextView textView4 = d44Var.c;
            h44 h44Var2 = d44Var.y;
            d09 d09Var = d44Var.e;
            mi6 mi6Var = d44Var.a;
            d44Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                mi6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = h44.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            h44.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            pj4.g(e, r7);
                            if (charSequence == null) {
                            }
                            mi6Var.setText(charSequence);
                            textView = d44Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (d09Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            d44Var.a(z2, false);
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
                                mi6Var.setMovementMethod(new yl(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                pj4.g(e, r7);
                                if (charSequence == null) {
                                }
                                mi6Var.setText(charSequence);
                                textView = d44Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = h44.O1;
                                    if (!ztc.h(h44Var2.a).p()) {
                                    }
                                }
                                if (d09Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                d44Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new c44(d44Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                mi6Var.setText(charSequence);
            }
            textView = d44Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(on6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(on6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && d09Var != null) {
                Pattern pattern22 = h44.O1;
                if (!ztc.h(h44Var2.a).p()) {
                    d09Var.setVisibility(0);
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
            if (d09Var != null) {
                d09Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = h44.O1;
                if (l47.d0(h44Var2.a).D0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    d44Var.a(z2, false);
                }
            }
            z2 = false;
            d44Var.a(z2, false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View g44Var;
        h44 h44Var = this.c;
        if (i == 0) {
            view = h44Var.m1;
        } else {
            if (i == 1) {
                g44Var = new a44(h44Var.getContext());
            } else if (i == 2) {
                view = new d44(h44Var, h44Var.getContext(), h44Var.n1.c.length <= 1);
            } else if (i == 3) {
                g44Var = new TextView(h44Var.getContext());
            } else if (i == 4) {
                g44Var = new g44(h44Var.getContext());
                int i2 = j6c.wf;
                Pattern pattern = h44.O1;
                m7c.h(i2, h44Var.K0, g44Var);
                on9 on9Var = new on9(-1, cm.h1());
                ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(14.0f);
                g44Var.setLayoutParams(on9Var);
            } else {
                view = null;
            }
            view = g44Var;
        }
        return new lm9(view);
    }
}
