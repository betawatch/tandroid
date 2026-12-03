// default package

import java.io.File;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vr6 extends File {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr6(File file, String str, byte b) {
        super(file, str);
        this.a = b;
    }

    @Override // java.io.File
    public final boolean delete() {
        switch (this.a) {
            case 0:
                if (e21.a) {
                    ve4.d("delete voice file (trimmed)");
                }
                break;
            default:
                if (e21.a) {
                    ve4.d("delete voice file (from resume)");
                }
                break;
        }
        return super.delete();
    }
}
