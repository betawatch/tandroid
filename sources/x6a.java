// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x6a implements f8a {
    public final /* synthetic */ y6a a;

    public x6a(y6a y6aVar) {
        this.a = y6aVar;
    }

    @Override // f8a
    public final void onRejoinRequested() {
        an.h3(new bx9(this, (byte) 12));
    }

    @Override // f8a
    public final void onStreamChannels(ArrayList arrayList) {
        an.h3(new wz9(this, arrayList, (byte) 14));
    }
}
