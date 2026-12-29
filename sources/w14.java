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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w14 extends bh9 {
    public final /* synthetic */ f24 c;

    public w14(f24 f24Var) {
        this.c = f24Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 1;
    }

    public final int E(int i) {
        f24 f24Var = this.c;
        t14 t14Var = f24Var.n1;
        int i2 = f24Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = t14Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (t14Var.c.length > 1) {
                size = Math.min(f24Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // gh9
    public final int b() {
        int i;
        ArrayList arrayList;
        f24 f24Var = this.c;
        t14 t14Var = f24Var.n1;
        ?? r1 = (t9f.h(f24Var.a).p() || (arrayList = t14Var.b) == null || arrayList.size() != 1 || !dc7.i4((TLRPC.TL_messages_stickerSet) t14Var.b.get(0))) ? 0 : 1;
        f24Var.B1 = r1;
        int i2 = r1 + 1;
        if (t14Var.c != null) {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = t14Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    i = (arrayListArr.length == 1 ? arrayList2.size() : Math.min(t14Var.f.w1.J << 1, arrayList2.size())) + i + 1;
                }
                i3++;
            }
        } else {
            i = 0;
        }
        return Math.max(0, t14Var.c.length - 1) + i2 + i;
    }

    @Override // gh9
    public final int d(int i) {
        f24 f24Var = this.c;
        t14 t14Var = f24Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (f24Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = t14Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (t14Var.c.length > 1) {
                size = Math.min(f24Var.w1.J << 1, size);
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        c44 c44Var;
        TLRPC.Document document;
        boolean z;
        TextView textView;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        ?? r7;
        ArrayList<TLRPC.Document> arrayList;
        f24 f24Var = this.c;
        pd5 pd5Var = f24Var.w1;
        t14 t14Var = f24Var.n1;
        int i2 = i - 1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        CharSequence charSequence = null;
        charSequence = null;
        charSequence = null;
        byte b = 1;
        if (i3 == 1) {
            if (f24Var.B1) {
                i2 = i - 2;
            }
            y14 y14Var = (y14) view;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                ArrayList[] arrayListArr = t14Var.c;
                if (i4 >= arrayListArr.length) {
                    c44Var = null;
                    break;
                }
                int size = arrayListArr[i4].size();
                if (t14Var.c.length > 1) {
                    size = Math.min(pd5Var.J << 1, size);
                }
                if (i2 > i5 && i2 <= i5 + size) {
                    c44Var = (c44) t14Var.c[i4].get((i2 - i5) - 1);
                    break;
                } else {
                    i5 += size + 2;
                    i4++;
                }
            }
            nn nnVar = y14Var.a;
            if (nnVar != null || c44Var == null) {
                if (c44Var == null) {
                    if (nnVar == null) {
                        return;
                    }
                } else if (nnVar.documentId == c44Var.b) {
                    return;
                }
            }
            if (c44Var == null) {
                y14Var.a = null;
                return;
            }
            wac wacVar = new wac();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = c44Var.a;
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            wacVar.id = stickerSet2.id;
            wacVar.short_name = stickerSet2.short_name;
            wacVar.access_hash = stickerSet2.access_hash;
            if (tL_messages_stickerSet.documents != null) {
                for (int i6 = 0; i6 < c44Var.a.documents.size(); i6++) {
                    document = c44Var.a.documents.get(i6);
                    if (document != null && document.id == c44Var.b) {
                        break;
                    }
                }
            }
            document = null;
            if (document != null) {
                y14Var.a = new nn(document, (Paint.FontMetricsInt) null);
                return;
            } else {
                y14Var.a = new nn(c44Var.b, (Paint.FontMetricsInt) null);
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(1, 13.0f);
                ane.X(textView2, yle.If, f24Var.K0);
                textView2.setText(nm.X2(fj6.M0(2131746538, null)));
                textView2.setPadding(nm.M(14.0f), 0, nm.M(30.0f), nm.M(14.0f));
                return;
            }
            return;
        }
        if (f24Var.B1 && i2 > 0) {
            i2 = i - 2;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList[] arrayListArr2 = t14Var.c;
            if (i7 >= arrayListArr2.length) {
                break;
            }
            int size2 = arrayListArr2[i7].size();
            if (t14Var.c.length > 1) {
                size2 = Math.min(pd5Var.J << 1, size2);
            }
            if (i2 == i8) {
                break;
            }
            i8 += size2 + 2;
            i7++;
        }
        ArrayList arrayList2 = t14Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (arrayList2 == null || i7 >= arrayList2.size()) ? null : (TLRPC.TL_messages_stickerSet) t14Var.b.get(i7);
        if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents != null) {
            for (int i9 = 0; i9 < tL_messages_stickerSet2.documents.size(); i9++) {
                if (!dc7.A3(tL_messages_stickerSet2.documents.get(i9))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (i7 < t14Var.c.length) {
            b24 b24Var = (b24) view;
            int size3 = (tL_messages_stickerSet2 == null || (arrayList = tL_messages_stickerSet2.documents) == null) ? 0 : arrayList.size();
            TextView textView3 = b24Var.d;
            TextView textView4 = b24Var.c;
            f24 f24Var2 = b24Var.y;
            uu8 uu8Var = b24Var.e;
            od6 od6Var = b24Var.a;
            b24Var.r = tL_messages_stickerSet2;
            if (tL_messages_stickerSet2 == null || tL_messages_stickerSet2.set == null) {
                od6Var.setText((CharSequence) null);
            } else {
                try {
                    Pattern pattern = f24.O1;
                    if (pattern == null) {
                        try {
                            pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                            f24.O1 = pattern;
                        } catch (Exception e) {
                            e = e;
                            r7 = b;
                            charSequence = charSequence;
                            ug4.g(e, r7);
                            if (charSequence == null) {
                            }
                            od6Var.setText(charSequence);
                            textView = b24Var.b;
                            if (textView != null) {
                            }
                            if (z) {
                            }
                            if (uu8Var != null) {
                            }
                            if (textView4 != null) {
                            }
                            if (textView3 != null) {
                            }
                            if (tL_messages_stickerSet2 != null) {
                            }
                            z2 = false;
                            b24Var.a(z2, false);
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
                                od6Var.setMovementMethod(new jm(b));
                                r6 = spannableStringBuilder;
                            } catch (Exception e2) {
                                e = e2;
                                r7 = b;
                                charSequence = spannableStringBuilder;
                                ug4.g(e, r7);
                                if (charSequence == null) {
                                }
                                od6Var.setText(charSequence);
                                textView = b24Var.b;
                                if (textView != null) {
                                }
                                if (z) {
                                    Pattern pattern2 = f24.O1;
                                    if (!t9f.h(f24Var2.a).p()) {
                                    }
                                }
                                if (uu8Var != null) {
                                }
                                if (textView4 != null) {
                                }
                                if (textView3 != null) {
                                }
                                if (tL_messages_stickerSet2 != null) {
                                }
                                z2 = false;
                                b24Var.a(z2, false);
                            }
                        }
                        int start = matcher.start();
                        int end = matcher.end();
                        if (tL_messages_stickerSet2.set.title.charAt(start) != '@') {
                            start++;
                        }
                        r6.setSpan(new a24(b24Var, tL_messages_stickerSet2.set.title.subSequence(start + 1, end).toString()), start, end, 0);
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
                od6Var.setText(charSequence);
            }
            textView = b24Var.b;
            if (textView != null) {
                if (tL_messages_stickerSet2 == null || (stickerSet = tL_messages_stickerSet2.set) == null || stickerSet.emojis) {
                    textView.setText(fj6.G(size3, "EmojiCount", new Object[0]));
                } else {
                    textView.setText(fj6.G(size3, "Stickers", new Object[0]));
                }
            }
            if (z && uu8Var != null) {
                Pattern pattern22 = f24.O1;
                if (!t9f.h(f24Var2.a).p()) {
                    uu8Var.setVisibility(0);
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
            if (uu8Var != null) {
                uu8Var.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (tL_messages_stickerSet2 != null) {
                Pattern pattern3 = f24.O1;
                if (zz6.e0(f24Var2.a).E0(tL_messages_stickerSet2.set.id, true)) {
                    z2 = true;
                    b24Var.a(z2, false);
                }
            }
            z2 = false;
            b24Var.a(z2, false);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View e24Var;
        f24 f24Var = this.c;
        if (i == 0) {
            view = f24Var.m1;
        } else {
            if (i == 1) {
                e24Var = new y14(f24Var.getContext());
            } else if (i == 2) {
                view = new b24(f24Var, f24Var.getContext(), f24Var.n1.c.length <= 1);
            } else if (i == 3) {
                e24Var = new TextView(f24Var.getContext());
            } else if (i == 4) {
                e24Var = new e24(f24Var.getContext());
                int i2 = yle.wf;
                Pattern pattern = f24.O1;
                ane.h(i2, f24Var.K0, e24Var);
                oh9 oh9Var = new oh9(-1, nm.i1());
                ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(14.0f);
                e24Var.setLayoutParams(oh9Var);
            } else {
                view = null;
            }
            view = e24Var;
        }
        return new mg9(view);
    }
}
