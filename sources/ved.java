// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ved implements rb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qib b;

    public ved(qib qibVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qibVar);
        this.b = qibVar;
    }

    @Override // rb8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
