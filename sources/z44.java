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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z44 extends no9 {
    public final /* synthetic */ i54 c;

    public z44(i54 i54Var) {
        this.c = i54Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 1;
    }

    public final int E(int i) {
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        int i2 = i54Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = v44Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (v44Var.c.length > 1) {
                size = Math.min(i54Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // to9
    public final int b() {
        int i;
        ArrayList arrayList;
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        ?? r1 = (mfe.h(i54Var.a).p() || (arrayList = v44Var.b) == null || arrayList.size() != 1 || !vh7.g4((TLRPC.TL_messages_stickerSet) v44Var.b.get(0))) ? 0 : 1;
        i54Var.B1 = r1;
        int i2 = r1 + 1;
        if (v44Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = v44Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(v44Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, v44Var.c.length - 1) + i2 + i;
    }

    @Override // to9
    public final int d(int i) {
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (i54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = v44Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (v44Var.c.length > 1) {
                size = Math.min(i54Var.w1.J << 1, size);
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        q74 q74Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        i54 i54Var = this.c;
        rh5 rh5Var = i54Var.w1;
        v44 v44Var = i54Var.n1;
        int i2 = i - 1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (i54Var.B1) {
                i2 = i - 2;
            }
            b54 b54Var = (b54) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = v44Var.c;
                if (i4 >= arrayListArr.length) {
                    q74Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (v44Var.c.length > 1) {
                    size = Math.min(rh5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    q74Var = (q74) v44Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            ao aoVar = b54Var.a;
            if (aoVar != null || q74Var == null) {
                if (q74Var == null) {
                    if (aoVar == null) {
                        return;
                    }
                } else if (aoVar.documentId == q74Var.b) {
                    return;
                }
            }
            if (q74Var == null) {
                b54Var.a = null;
                return;
            }
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q74Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.short_name = stickerSet2.short_name;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < q74Var.a.documents.size(); i6++) {
                    document = q74Var.a.documents.get(i6);
                    if (document != null && document.id == q74Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                b54Var.a = new ao(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                b54Var.a = new ao(q74Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                qsd.X(textView2, ord.If, i54Var.K0);
                textView2.setText(an.X2(qo6.M0(2131746571, null)));
                textView2.setPadding(an.M(14.0f), 0, an.M(30.0f), an.M(14.0f));
                return;
            }
            return;
        }
        if (i54Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = v44Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (v44Var.c.length > 1) {
                size2 = Math.min(rh5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = v44Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) v44Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!vh7.y3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < v44Var.c.length) {
            e54 e54Var = (e54) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = e54Var.d;
            TextView textView4 = e54Var.c;
            i54 i54Var2 = e54Var.y;
            n19 n19Var = e54Var.e;
            pj6 pj6Var = e54Var.a;
            e54Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                pj6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = i54.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            i54.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            mk4.g(e, r7);
                            if (charSequence == null) {
                            }
                            pj6Var.setText(charSequence);
                            textView = e54Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (n19Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            e54Var.a(z2, false);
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
                                pj6Var.setMovementMethod(new wm(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                mk4.g(e, r7);
                                if (charSequence == null) {
                                }
                                pj6Var.setText(charSequence);
                                textView = e54Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = i54.O1;
                                    if (!mfe.h(i54Var2.a).p()) {
                                    }
                                }
                                if (n19Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                e54Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new d54(e54Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                pj6Var.setText(charSequence);
            }
            textView = e54Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(qo6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(qo6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && n19Var != null) {
                Pattern pattern22 = i54.O1;
                if (!mfe.h(i54Var2.a).p()) {
                    n19Var.setVisibility(0);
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
            if (n19Var != null) {
                n19Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = i54.O1;
                if (q57.e0(i54Var2.a).E0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    e54Var.a(z2, false);
                }
            }
            z2 = false;
            e54Var.a(z2, false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View h54Var;
        i54 i54Var = this.c;
        if (i == 0) {
            view = i54Var.m1;
        } else {
            if (i == 1) {
                h54Var = new b54(i54Var.getContext());
            } else if (i == 2) {
                view = new e54(i54Var, i54Var.getContext(), i54Var.n1.c.length <= 1);
            } else if (i == 3) {
                h54Var = new TextView(i54Var.getContext());
            } else if (i == 4) {
                h54Var = new h54(i54Var.getContext());
                int i2 = ord.wf;
                Pattern pattern = i54.O1;
                qsd.h(i2, i54Var.K0, h54Var);
                bp9 bp9Var = new bp9(-1, an.i1());
                ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(14.0f);
                h54Var.setLayoutParams(bp9Var);
            } else {
                view = null;
            }
            view = h54Var;
        }
        return new yn9(view);
    }
}
