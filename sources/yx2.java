// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yx2 implements zx2 {
    public final ContentInfo.Builder a;

    public yx2(ClipData clipData, int i) {
        this.a = xx2.a(clipData, i);
    }

    @Override // zx2
    public final dy2 build() {
        return new dy2(new by2(this.a.build()));
    }

    @Override // zx2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // zx2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // zx2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
