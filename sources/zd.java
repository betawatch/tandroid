// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zd extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public zd(wi9 wi9Var) {
        this.b = new WeakReference(wi9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        k37 k37Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        break;
                    }
                } else {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                }
                break;
            default:
                wi9 wi9Var = (wi9) this.b.get();
                if (wi9Var != null) {
                    SparseArray sparseArray = wi9Var.n;
                    cj9 cj9Var = wi9Var.r;
                    ArrayList arrayList = cj9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    xi9 xi9Var = null;
                    xi9 xi9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == wi9Var.h) {
                                wi9Var.h = 0;
                                if (cj9Var.H == wi9Var) {
                                    cj9Var.q();
                                }
                            }
                            if (((zi9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                zi9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (wi9Var.f == 0 && i3 == wi9Var.h && i4 >= 1) {
                                    wi9Var.h = 0;
                                    wi9Var.f = i4;
                                    zs4 a = zs4.a(bundle);
                                    if (cj9Var.H == wi9Var) {
                                        cj9Var.g(a);
                                    }
                                    if (cj9Var.H == wi9Var) {
                                        cj9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((xi9) arrayList.get(i5)).b(cj9Var.H);
                                            i5++;
                                        }
                                        s27 s27Var = (s27) cj9Var.h;
                                        if (s27Var != null) {
                                            wi9 wi9Var2 = cj9Var.H;
                                            int i6 = wi9Var2.d;
                                            wi9Var2.d = i6 + 1;
                                            wi9Var2.b(10, i6, 0, s27Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                zi9 zi9Var = (zi9) sparseArray.get(i3);
                                if (zi9Var != null) {
                                    sparseArray.remove(i3);
                                    zi9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((zi9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    zi9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (wi9Var.f != 0) {
                                    zs4 a2 = zs4.a(bundle4);
                                    if (cj9Var.H == wi9Var) {
                                        cj9Var.g(a2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                zi9 zi9Var2 = (zi9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    zi9Var2.getClass();
                                    zi9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    zi9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (wi9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    q27 q27Var = bundle7 != null ? new q27(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            k37Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            k37Var = new k37(bundle9 != null ? new q27(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(k37Var);
                                    }
                                    if (cj9Var.H == wi9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                xi9 xi9Var3 = (xi9) obj3;
                                                if (xi9Var3.a() == i4) {
                                                    xi9Var2 = xi9Var3;
                                                }
                                            }
                                        }
                                        if (xi9Var2 instanceof aj9) {
                                            ((aj9) xi9Var2).l(q27Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (cj9Var.H == wi9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        xi9 xi9Var4 = (xi9) obj4;
                                        if (xi9Var4.a() == i4) {
                                            xi9Var = xi9Var4;
                                        }
                                    }
                                }
                                o79 o79Var = cj9Var.J;
                                if (o79Var != null && (xi9Var instanceof m37)) {
                                    m37 m37Var = (m37) xi9Var;
                                    n75 n75Var = (n75) ((ji3) o79Var.b).c;
                                    if (n75Var.e == m37Var) {
                                        n75Var.i(n75Var.c(), 2);
                                    }
                                }
                                arrayList.remove(xi9Var);
                                xi9Var.c();
                                cj9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = cj9.K;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zd() {
    }
}
