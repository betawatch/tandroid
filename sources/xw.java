// default package

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xw implements ei8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public xw(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // ei8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && ox.g(this.a, get(i));
    }

    @Override // ei8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize x;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo e = ox.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (e != null && (x = qe4.x(e.sizes, ol.Z0(false), false, null, false)) != null) {
                    return ox.c(x);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = ox.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return ox.c(a);
            }
        }
        return null;
    }

    @Override // ei8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = qe4.x(((TLRPC.Photo) d).sizes, ol.Z0(false), false, null, false);
        }
        return qe4.s(null, d);
    }

    @Override // ei8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                return ox.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return ox.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // ei8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !ox.g(this.a, get(i))) {
            px pxVar = this.c.v0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            pxVar.getClass();
            if (px.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // ei8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize x;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (x = qe4.x(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = x.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return x;
        }
        TLRPC.PhotoSize x2 = qe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
        if (x2 == null) {
            iArr[0] = -1;
            return null;
        }
        int i2 = x2.size;
        iArr[0] = i2;
        if (i2 == 0) {
            iArr[0] = -1;
        }
        return x2;
    }

    @Override // ei8
    public final Object g() {
        return this.a;
    }

    @Override // ei8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // ei8
    public final List getAll() {
        return this.b;
    }

    @Override // ei8
    public final void h(TL_iv.PageBlock pageBlock) {
        o oVar = this.c;
        int childCount = oVar.v0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oVar.v0[0].b.getChildAt(i);
            if (childAt instanceof bw) {
                bw bwVar = (bw) childAt;
                int indexOf = bwVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    bwVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // ei8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence i(int i) {
        SpannableStringBuilder spannableStringBuilder;
        TL_iv.PageBlock pageBlock = get(i);
        Object[] objArr = 0;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            String str = ((TL_iv.pageBlockPhoto) pageBlock).url;
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ww(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                o oVar = this.c;
                oVar.getClass();
                TL_iv.RichText t = o.t(2, pageBlock);
                CharSequence z = o.z(oVar, this.a, null, t, t, pageBlock, -ol.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                nrb[] nrbVarArr = (nrb[]) spannable.getSpans(0, z.length(), nrb.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (nrbVarArr != null && nrbVarArr.length > 0) {
                    for (int i2 = 0; i2 < nrbVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new ww(this, nrbVarArr[i2].b, (byte) 1), spannable.getSpanStart(nrbVarArr[i2]), spannable.getSpanEnd(nrbVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // ei8
    public final int j() {
        return this.b.size();
    }
}
