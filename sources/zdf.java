// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zdf implements im8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ m7b b;

    public zdf(m7b m7bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(m7bVar);
        this.b = m7bVar;
    }

    @Override // im8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
