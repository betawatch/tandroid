// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xw5 implements yw5 {
    public final InputContentInfo a;

    public xw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // yw5
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override // yw5
    public final void b() {
        this.a.requestPermission();
    }

    @Override // yw5
    public final Uri c() {
        return this.a.getLinkUri();
    }

    @Override // yw5
    public final Object d() {
        return this.a;
    }

    @Override // yw5
    public final void e() {
        this.a.releasePermission();
    }

    @Override // yw5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public xw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
