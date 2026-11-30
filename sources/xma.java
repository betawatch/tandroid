// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xma {
    public final int a;
    public final int b;
    public final wma c;
    public final vma d;
    public final /* synthetic */ yma e;

    public xma(yma ymaVar, Context context, int i) {
        this.e = ymaVar;
        this.b = i;
        int i2 = ymaVar.o2;
        ymaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new wma(this, context, i);
        this.d = new vma(ymaVar, context, i, false);
    }
}
