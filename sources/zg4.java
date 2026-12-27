// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zg4 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new zg4());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        Drawable drawable;
        bh4 bh4Var = (bh4) view;
        ah4 ah4Var = (ah4) zaeVar.H;
        int i = bh4.V;
        ArrayList arrayList = bh4Var.d;
        ArrayList arrayList2 = bh4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = ah4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    zh4 zh4Var = (zh4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    zh4Var.a(ah4Var.b.contains(Integer.valueOf(i3)), true);
                    zh4Var.setOnClickListener(new v0(ah4Var, i3, (byte) 7));
                }
                return;
            }
        }
        bh4Var.U = new ArrayList(ah4Var.a);
        bh4Var.b();
        ArrayList arrayList4 = ah4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            zh4 zh4Var2 = new zh4(bh4Var, bh4Var.getContext());
            zh4Var2.setTextSize(13.0f);
            zh4Var2.setTypeface(an.o());
            zh4Var2.setIncludeFontPadding(false);
            zh4Var2.setGravity(17);
            zh4Var2.setText(interestCategory.title);
            zh4Var2.setPadding(an.M(8.0f), 0, an.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                nn nnVar = new nn(an.M(19.0f), zh4Var2);
                zh4Var2.a = nnVar;
                nnVar.y = Integer.valueOf(bh4Var.b);
                zh4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = zh4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = o24.g(str);
                    if (drawable == null) {
                        drawable = o24.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        zh4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, an.M(19.0f), an.M(19.0f));
                zh4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                zh4Var2.setCompoundDrawablePadding(an.M(5.0f));
            }
            zh4Var2.a(ah4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            y4h.a(zh4Var2);
            zh4Var2.setContentDescription(interestCategory.title);
            zh4Var2.setOnClickListener(new pk3(ah4Var, interestCategory, (byte) 11));
            arrayList.add(zh4Var2);
            bh4Var.addView(zh4Var2);
        }
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        ah4 ah4Var = (ah4) zaeVar.H;
        ah4 ah4Var2 = (ah4) zaeVar2.H;
        return ah4Var.a.equals(ah4Var2.a) && ah4Var.b.equals(ah4Var2.b);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        bh4 bh4Var = new bh4(i, bqdVar, context);
        bh4Var.c.setText(oo6.M0(2131747868, null));
        return bh4Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return true;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
