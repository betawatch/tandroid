// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public wv3(lsb lsbVar) {
        this.a = (byte) 1;
        this.c = lsbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        pf6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((lsb) this.c).k0 == null || ((String) this.b) == null || pj9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((zv3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                lsb lsbVar = (lsb) obj;
                ocb ocbVar = lsbVar.m0;
                if (lsbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (lsbVar.w() && lsbVar.a()) {
                            if (!lsbVar.B()) {
                                CharSequence q = lsbVar.q();
                                if (q != null) {
                                    ol.g(q);
                                }
                            }
                            lsbVar.t();
                            lsbVar.e(true);
                            v6f v6fVar = lsbVar.D;
                            if (v6fVar != null) {
                                v6fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!lsbVar.I() && (r = lsbVar.r(lsbVar.W, false)) != null) {
                            lsbVar.u = 0;
                            lsbVar.v = r.length();
                            lsbVar.t();
                            lsbVar.v();
                            ol.r(ocbVar);
                            ol.d3(ocbVar);
                        }
                    } else if (itemId == 3) {
                        if (lsbVar.k0 != null) {
                            String language = pf6.D0().y.getLanguage();
                            jt jtVar = lsbVar.k0;
                            CharSequence q2 = lsbVar.q();
                            String str = (String) this.b;
                            ocb ocbVar2 = new ocb(this, (byte) 21);
                            o oVar = jtVar.a;
                            p9c.L0(oVar.M, oVar.N, str, language, q2, null, ocbVar2);
                        }
                        lsbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (lsbVar.w()) {
                            gsb gsbVar = lsbVar.W;
                            t87 messageObject = gsbVar instanceof ld2 ? ((ld2) gsbVar).getMessageObject() : null;
                            if (messageObject != null && lsbVar.q() != null) {
                                lsbVar.H(lsbVar.u, lsbVar.v, messageObject);
                                lsbVar.e(true);
                            }
                        }
                        lsbVar.t();
                    } else if (itemId == 16908320) {
                        lsbVar.C();
                        lsbVar.t();
                    } else if (itemId == 16908322) {
                        lsbVar.G();
                        lsbVar.t();
                    } else {
                        lsbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((zv3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, pf6.M0(2131746154, null));
                menu.add(0, 3, 2, pf6.M0(2131743597, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((zv3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        lsb lsbVar;
        gsb gsbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((lsb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((lsb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (gsbVar = (lsbVar = (lsb) this.c).W) != null) {
                    CharSequence r = lsbVar.r(gsbVar, false);
                    if (!((lsb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((lsb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        lsb lsbVar2 = (lsb) this.c;
                        if (lsbVar2.Z || (lsbVar2.u <= 0 && lsbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((lsb) this.c) instanceof mn9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    lsb lsbVar3 = (lsb) this.c;
                    if (lsbVar3 instanceof mn9) {
                        try {
                            ksb ksbVar = lsbVar3.C;
                            context = ksbVar != null ? ksbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                lsb lsbVar4 = (lsb) this.c;
                if (lsbVar4.k0 == null || lsbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    kye.b(((lsb) this.c).q().toString(), new xrb(this, menu), new xrb(this, menu), false);
                }
                return true;
        }
    }

    public wv3(zv3 zv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = zv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
