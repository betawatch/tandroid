// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zw5 implements ax5 {
    public final InputContentInfo a;

    public zw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ax5
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override // ax5
    public final void b() {
        this.a.requestPermission();
    }

    @Override // ax5
    public final Uri c() {
        return this.a.getLinkUri();
    }

    @Override // ax5
    public final Object d() {
        return this.a;
    }

    @Override // ax5
    public final void e() {
        this.a.releasePermission();
    }

    @Override // ax5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public zw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
